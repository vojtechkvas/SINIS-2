package cz.cvut.fit.kvasvojt.sinis.modules.network.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Switch;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.SwitchRepository;
import org.springframework.stereotype.Service;

@Service
public class SwitchService extends AbstractDeleteService<Switch> {

    private final SwitchRepository switchRepository;

    public SwitchService(SwitchRepository switchRepository) {
        this.switchRepository = switchRepository;
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<Switch, Long> getRepository() {
        return this.switchRepository;
    }


    @Override
    public Switch create(Switch e) {

        if (this.switchRepository.existActiveSwitch(e.getName())) {
            throw new AttributeOfEntityTakenException("Switch already exist with name: " + e.getName());
        }

        return super.create(e);
    }
}
