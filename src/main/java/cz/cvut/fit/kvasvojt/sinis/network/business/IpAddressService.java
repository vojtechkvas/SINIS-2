package cz.cvut.fit.kvasvojt.sinis.network.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.network.domain.IpAddress;
import cz.cvut.fit.kvasvojt.sinis.network.repository.DeviceRepository;
import cz.cvut.fit.kvasvojt.sinis.network.repository.IpAddressRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.net.InetAddress;
import java.util.Optional;

@Service
public class IpAddressService extends AbstractService<IpAddress> {
    private final IpAddressRepository ipAddressRepository;

    public IpAddressService(IpAddressRepository ipAddressRepository) {
        this.ipAddressRepository = ipAddressRepository;
    }

    @Override
    protected JpaRepository<IpAddress, Long> getRepository() {
        return this.ipAddressRepository;
    }

/*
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

*/

    public Optional<IpAddress> getByIpv4(InetAddress ipv4) {
        return ipAddressRepository.findByIPv4CAST(ipv4);
    }
}
