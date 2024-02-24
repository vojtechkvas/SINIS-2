package cz.cvut.fit.kvasvojt.sinis.network.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.printer.business.TransactionService;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Switch;
import cz.cvut.fit.kvasvojt.sinis.network.repository.SwitchRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class SwitchService extends AbstractDeleteService<Switch> {

    private final SwitchRepository switchRepository;

    public SwitchService(SwitchRepository switchRepository) {
        this.switchRepository = switchRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<Switch, Long> getRepository() {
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
