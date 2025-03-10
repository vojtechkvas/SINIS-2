package cz.cvut.fit.kvasvojt.sinis.modules.network.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.StaticIpAddressAssociated;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.StaticIpAddressAssociatedRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.StaticIpAddressRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.net.Inet6Address;

@Service
public class StaticIpAddressAssociatedService extends AbstractDeleteService<StaticIpAddressAssociated> {
    private final StaticIpAddressAssociatedRepository staticIpAddressAssociatedRepository;
    private final StaticIpAddressRepository staticIpAddressRepository;

    public StaticIpAddressAssociatedService(StaticIpAddressAssociatedRepository staticIpAddressAssociatedRepository, StaticIpAddressRepository staticIpAddressRepository) {
        this.staticIpAddressAssociatedRepository = staticIpAddressAssociatedRepository;
        this.staticIpAddressRepository = staticIpAddressRepository;
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<StaticIpAddressAssociated, Long> getRepository() {
        return this.staticIpAddressAssociatedRepository;
    }


    public Iterable<StaticIpAddressAssociated> getByMemberId(Long idMember) {
        return staticIpAddressAssociatedRepository.findByMemberId(idMember);
    }

    public Page<StaticIpAddressAssociated> getByDeviceId(Pageable pageable, Long idMember, boolean isNotDeleted) {
        if (isNotDeleted) {
            return staticIpAddressAssociatedRepository.findByDeviceIdAndDeletedAtIsNull(pageable, idMember);
        } else {
            return staticIpAddressAssociatedRepository.findByDeviceId(pageable, idMember);
        }
    }


    @Override
    public StaticIpAddressAssociated create(StaticIpAddressAssociated staticIpAddressAssociated) {

        if (!staticIpAddressAssociated.getStaticIpAddress().isAssignable()) {
            throw new AttributeOfEntityTakenException("StaticIpAddress is not assignable.");
        }
        if (!staticIpAddressAssociated.getDevice().isEnableIpv6() && staticIpAddressAssociated.getStaticIpAddress().getIpAddress() instanceof Inet6Address) {
            throw new AttributeOfEntityTakenException("IPv6 is not enabled.");
        }

        if (staticIpAddressAssociatedRepository.isTaken(staticIpAddressAssociated.getStaticIpAddress().getIdStaticIpAddress())) {
            throw new AttributeOfEntityTakenException("StaticIpAddressAssociated already exist or IP address cannot be associated.");
        }

        return super.create(staticIpAddressAssociated);
    }
}
