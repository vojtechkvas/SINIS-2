package cz.cvut.fit.kvasvojt.sinis.network.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.network.domain.IpAddress;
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


    public IpAddress getByIpv4(InetAddress ipv4) {

        return ipAddressRepository.findByIPv4(ipv4)
                .orElseThrow(() -> new MyEntityNotFoundException("IPv4 " + ipv4 + " not found."));
    }

    public IpAddress getAvailable() {
        return ipAddressRepository.findAvailable()
                .orElseThrow(() -> new MyEntityNotFoundException("Did not find available IPv4."));
    }
}
