package cz.cvut.fit.kvasvojt.sinis.modules.network.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.exception.NumberOfActiveDevicesExceededException;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.StaticIpAddress;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.StaticIpAddressRepository;
import org.springframework.stereotype.Service;

import java.net.InetAddress;

@Service
public class StaticIpAddressService extends AbstractDeleteService<StaticIpAddress> {
    private final StaticIpAddressRepository staticIpAddressRepository;

    public StaticIpAddressService(StaticIpAddressRepository staticIpAddressRepository) {
        this.staticIpAddressRepository = staticIpAddressRepository;
    }


    public StaticIpAddress getByIpv4(InetAddress ipAddress) {

        return staticIpAddressRepository.findByIpAddress(ipAddress)
                .orElseThrow(() -> new MyEntityNotFoundException("IpAddress " + ipAddress + " not found."));
    }


    @Override
    public StaticIpAddress create(StaticIpAddress ipAddress) {

        if (staticIpAddressRepository.existsByIpAddress(ipAddress.getIpAddress())) {
            throw new NumberOfActiveDevicesExceededException("StaticIpAddress already exist.");
        }

        return super.create(ipAddress);
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<StaticIpAddress, Long> getRepository() {
        return this.staticIpAddressRepository;
    }


}
