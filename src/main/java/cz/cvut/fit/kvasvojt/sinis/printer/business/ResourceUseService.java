package cz.cvut.fit.kvasvojt.sinis.printer.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.ResourceUse;
import cz.cvut.fit.kvasvojt.sinis.printer.repository.ResourceUseRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class ResourceUseService extends AbstractService<ResourceUse> {

    private final ResourceUseRepository resourceUseRepository;

    public ResourceUseService(ResourceUseRepository resourceUseRepository) {
        this.resourceUseRepository = resourceUseRepository;
    }

    @Override
    protected JpaRepository<ResourceUse, Long> getRepository() {
        return this.resourceUseRepository;
    }

}
