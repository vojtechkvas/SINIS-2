package cz.cvut.fit.kvasvojt.sinis.modules.network.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.exception.NumberOfActiveDevicesExceededException;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.IpAddress;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.IpAddressRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.net.InetAddress;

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


    public IpAddress getByIpv4(InetAddress ipv4) {

        return ipAddressRepository.findByIPv4(ipv4)
                .orElseThrow(() -> new MyEntityNotFoundException("IPv4 " + ipv4 + " not found."));
    }

    public IpAddress getAvailable() {
        return ipAddressRepository.findAvailable()
                .orElseThrow(() -> new MyEntityNotFoundException("Did not find available IPv4."));
    }

    @Override
    public IpAddress create(IpAddress ipAddress) {

        if (ipAddressRepository.existsByIpv4(ipAddress.getIpv4())) {
            throw new NumberOfActiveDevicesExceededException("IpAddress already exist.");
        }

        return super.create(ipAddress);
    }

}
