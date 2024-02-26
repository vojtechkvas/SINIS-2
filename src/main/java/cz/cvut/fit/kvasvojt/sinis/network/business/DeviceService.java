package cz.cvut.fit.kvasvojt.sinis.network.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.FailToSaveOrInsertInDatabaseException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.network.domain.IpAddress;
import cz.cvut.fit.kvasvojt.sinis.network.repository.DeviceRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import org.springframework.stereotype.Service;

import java.net.InetAddress;

@Service
public class DeviceService extends AbstractDeleteService<Device> {
    private final DeviceRepository deviceRepository;
    private final IpAddressService ipAddressService;

    public DeviceService(DeviceRepository deviceRepository, IpAddressService ipAddressService) {
        this.deviceRepository = deviceRepository;
        this.ipAddressService = ipAddressService;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<Device, Long> getRepository() {
        return this.deviceRepository;
    }


    public Iterable<Device> getValid(Boolean isValid) {
        if (isValid) {
            return deviceRepository.findValid(MembershipTypeEnum.BASIC_MEMBERSHIP);
        } else {
            return getAll();
        }
    }

    public Iterable<Device> getByMemberId(Long memberId, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return deviceRepository.findByMemberIdAndDeletedAtIsNull(memberId);
        } else {
            return deviceRepository.findByMemberId(memberId);
        }
    }

    public Device create(Device newDevice, InetAddress getIpv4) {

        IpAddress ipAddress = this.ipAddressService.getByIpv4(getIpv4);

        newDevice.setIpAddress(ipAddress);
        return create(newDevice);
    }

    @Override
    public Device create(Device device) {

        if (deviceRepository.existsMacAddress(device.getMacAddress())) {
            throw new AttributeOfEntityTakenException("Mac " + device.getMacAddress() + " is already taken.");
        }

        if (device.getIpv6() != null && deviceRepository.existsByIpv6(device.getIpv6())) {
            throw new AttributeOfEntityTakenException("IPv6 " + device.getIpv6().getHostAddress() + " is already taken.");
        }

        if (device.getIpAddress() != null && deviceRepository.existsByIpv4(device.getIpAddress().getIpv4())) {
            throw new AttributeOfEntityTakenException("IPv4 " + device.getIpAddress().getIpv4().getHostAddress() + " is already taken.");
        }

        return deviceRepository.insertDevice(
                device.getCreatedAt(),
                device.getCreatedBy().getId(),
                device.getCreatedComment(),
                device.getDescription(),
                device.getDns(),
                device.isEnableIp6(),
                device.getLastActivity(),
                device.getMacAddress(),
                device.getMember().getId(),
                device.getType(),
                device.getIpv6(),
                device.getIpAddress().getId()
        ).orElseThrow(() -> new FailToSaveOrInsertInDatabaseException("Device can not be saved."));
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

    public Device getByMacAddressAndIpv6AndIpv4(String macAddress, InetAddress ipv4, InetAddress ipv6) {

        Long deviceId = deviceRepository.findDeviceByMacAndIpv4AndIpv6(macAddress, ipv4, ipv6);

        if (deviceId == null) {
            return null;
        }

        return getEntityById(deviceId);


    }
}
