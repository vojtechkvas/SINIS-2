package cz.cvut.fit.kvasvojt.sinis.network.business;

import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.business.exception.EmailIsAlreadyTaken;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.network.business.exception.DeviceIsAlreadyTaken;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.network.domain.IpAddress;
import cz.cvut.fit.kvasvojt.sinis.network.repository.DeviceRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import org.hibernate.ObjectNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DeviceService extends AbstractDeleteService<Device> {
    private final DeviceRepository deviceRepository;
    private final IpAddressService ipAddressService;

    public DeviceService(DeviceRepository deviceRepository, IpAddressService ipAddressService) {
        this.deviceRepository = deviceRepository;
        this.ipAddressService = ipAddressService;
    }

    @Override
    protected JpaRepository<Device, Long> getRepository() {
        return this.deviceRepository;
    }


    public Iterable<Device> getValid(Boolean isValid) {
        if (isValid) {
            return deviceRepository.findValid(MembershipTypeEnum.BASIC_MEMBERSHIP);
        } else {
            return getAll();
        }
    }

    public Iterable<Device> readByMemberId(Long memberId, Boolean isDeletionRequested) {
        System.out.println("isDeletionRequested");
        if (isDeletionRequested) {
            return deviceRepository.findByMemberIdDeleted(memberId);
        } else {
            return deviceRepository.findByMemberIdNotDeleted(memberId);
        }
    }

    public Device create(Device newDevice, String getIpv4) {

        IpAddress ipAddress = this.ipAddressService.getByIpv4(getIpv4).orElseThrow(
                () -> new IllegalArgumentException(getIpv4 + " does not exist in the database.")
        );

        newDevice.setIpAddress(ipAddress);

        return create(newDevice);

    }

    @Override
    public Device create(Device device) {
        /*
        if (deviceRepository.existsByMacAddress(e.getMacAddress()) ) {
            throw new DeviceIsAlreadyTaken();
        }
        */

        return deviceRepository.insertDevice(

                device.getCreatedAt(),
                device.getCreatedBy().getId(),
                device.getCreatedComment(),
                //   device.getDeletedAt(),
                //   device.getDeletedBy().getId(),
                //   device.getDeletedComment(),
                device.getDescription(),
                device.getDns(),
                device.isEnableIp6(),
                device.getLastActivity(),
                device.getMacAddress(),
                device.getMember().getId(),
                device.getType(),
                device.getIpv6(),
                device.getIpAddress().getId()

        );
        //  return super.create(e);
    }


    @Override

    public Device delete(Member login, String comment, Device entity) {

        if (entity.isDeleted()) {
            throw new EntityAlreadyDeletedException();
        }

        entity.delete(login, comment);

        entity = deviceRepository.delete(
                entity.getIdDevice(),
                entity.getDeletedAt(),
                entity.getDeletedBy().getId(),
                entity.getDeletedComment()
        );
        return entity;
    }
}
