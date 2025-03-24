package cz.cvut.fit.kvasvojt.sinis.modules.network.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.Specification.IdSpecification;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.BlockAccessTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.exception.NumberOfActiveDevicesExceededException;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.DeviceRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.Specification.DeviceSpecification;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.net.InetAddress;
import java.util.Map;

@Service
public class DeviceService extends AbstractMemberService<Device> {

    private final DeviceRepository deviceRepository;

    @Value("${network.number_of_active_devices_per_user}")
    private int numberOfActiveDevicesPerUser;
    @Value("${network.free_internet_access_after_pre_registration}")
    private int freeAccessAfterPreRegistration;
    @Value("${network.free_internet_access_after_identity_check}")
    private int freeAccessAfterIdentityCheck;

    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    protected MemberRecordJpaRepository<Device, Long> getRepository() {
        return this.deviceRepository;
    }


    public Page<Device> getValid(Map<String, String> filterParams, Pageable pageable, boolean isValid) {


        if (isValid) {
            Specification<RecordableMember> spec = Specification.where(DeviceSpecification.isFreeInternetAccessAllowed(freeAccessAfterPreRegistration, freeAccessAfterIdentityCheck))
                    .or(DeviceSpecification.hasValidMembership(MembershipTypeEnum.BASIC_MEMBERSHIP))
                    .and(DeviceSpecification.isNotBlocked(BlockAccessTypeEnum.NETWORK_ACCESS))
                    .and(DeviceSpecification.isNotDeleted());

            return getAllFilteredByMember(filterParams, pageable, spec);
        } else {
            Specification<RecordableMember> spec = IdSpecification.conjunction();
            return getAllFilteredByMember(filterParams, pageable, spec);
        }



/*
        if (isValid) {
            return deviceRepository.findValid(pageable, MembershipTypeEnum.BASIC_MEMBERSHIP, BlockAccessTypeEnum.NETWORK_ACCESS, freeAccessAfterPreRegistration, freeAccessAfterIdentityCheck);
        } else {
            return getAll(pageable);
        }
        */
    }

    @Override
    public Device create(Device device) {

        if (deviceRepository.numberOfActiveDevices(device.getMember()) >= numberOfActiveDevicesPerUser) {
            throw new NumberOfActiveDevicesExceededException("Member already exceeded maximum of assigned devices. Maximum is " + numberOfActiveDevicesPerUser + ".");
        }


        if (deviceRepository.existsMacAddress(device.getMacAddress())) {
            throw new AttributeOfEntityTakenException("Mac " + device.getMacAddress() + " is already taken.");
        }

        // now can here be added static address
        return super.create(device);
    }


    public Device getByMacAddressAndIpv6AndIpv4(String macAddress, InetAddress ipv4, InetAddress ipv6) {

        Long deviceId = deviceRepository.findDeviceByMacAndIpv4AndIpv6(macAddress, ipv4, ipv6);

        if (deviceId == null) {
            return null;
        }

        return getEntityById(deviceId);
    }

    public Device getByMacAddress(String macAddress) {
        return deviceRepository.findByMacAddressAndDeletedAtIsNull(macAddress);

    }
}
