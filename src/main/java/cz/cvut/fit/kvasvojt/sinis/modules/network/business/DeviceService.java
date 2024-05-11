package cz.cvut.fit.kvasvojt.sinis.modules.network.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.BlockAccessTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.exception.NumberOfActiveDevicesExceededException;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.DeviceRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.InetAddress;

@Service
public class DeviceService extends AbstractMemberService<Device> {

    @Value("${network.number_of_active_devices_per_user}")
    private int numberOfActiveDevicesPerUser;

    @Value("${network.free_internet_access_after_pre_registration}")
    private int freeAccessAfterPreRegistration;

    @Value("${network.free_internet_access_after_identity_check}")
    private int freeAccessAfterIdentityCheck;

    private final DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    protected MemberRecordJpaRepository<Device, Long> getRepository() {
        return this.deviceRepository;
    }


    public Iterable<Device> getValid(Boolean isValid) {
        if (isValid) {
            return deviceRepository.findValid(MembershipTypeEnum.BASIC_MEMBERSHIP, BlockAccessTypeEnum.NETWORK_ACCESS, freeAccessAfterPreRegistration, freeAccessAfterIdentityCheck);
        } else {
            return getAll();
        }
    }

    public Iterable<Device> getByMemberId(Long idMember, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return deviceRepository.findByMemberIdAndDeletedAtIsNull(idMember);
        } else {
            return deviceRepository.findByMemberId(idMember);
        }
    }


    @Override
    public Device create(Device device) {

        if (deviceRepository.numberOfActiveDevices(device.getMember()) >= numberOfActiveDevicesPerUser) {
            throw new NumberOfActiveDevicesExceededException("Member already exceeded maximum of assigned devices. Maximum is " + numberOfActiveDevicesPerUser + ".");
        }


        if (deviceRepository.existsMacAddress(device.getMacAddress())) {
            throw new AttributeOfEntityTakenException("Mac " + device.getMacAddress() + " is already taken.");
        }

        if (device.getIpv6Address() != null && deviceRepository.existsByIpv6(device.getIpv6Address())) {
            throw new AttributeOfEntityTakenException("IPv6 " + device.getIpv6Address().getHostAddress() + " is already taken.");
        }

        if (device.getIpAddress() != null && deviceRepository.existsByIpv4(device.getIpAddress().getIpv4())) {
            throw new AttributeOfEntityTakenException("IPv4 " + device.getIpAddress().getIpv4().getHostAddress() + " is already taken.");
        }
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
