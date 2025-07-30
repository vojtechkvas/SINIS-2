package cz.cvut.fit.kvasvojt.sinis.modules.network.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.IpPool;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.IpPoolRepository;
import org.springframework.stereotype.Service;

@Service
public class IpPoolService extends AbstractDeleteService<IpPool> {

    private final IpPoolRepository ipPoolRepository;

    public IpPoolService(IpPoolRepository ipPoolRepository) {
        this.ipPoolRepository = ipPoolRepository;
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<IpPool, Long> getRepository() {
        return this.ipPoolRepository;
    }


    @Override
    public IpPool create(IpPool e) {

        if (this.ipPoolRepository.existActiveIpPool  (  e.getName())) {
            throw new AttributeOfEntityTakenException("IpPool already exist with name: " + e.getName());
        }

        return super.create(e);
    }
}
