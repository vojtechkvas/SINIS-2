package cz.cvut.fit.kvasvojt.sinis.modules.stuff.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.enums.StuffTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.repository.StuffRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class StuffService extends AbstractService<Stuff> {
    private final StuffRepository stuffRepository;

    public StuffService(StuffRepository stuffRepository) {
        this.stuffRepository = stuffRepository;
    }

    @Override
    protected JpaRepository<Stuff, Long> getRepository() {
        return this.stuffRepository;
    }

    public Stuff getByType(StuffTypeEnum type) {
        return stuffRepository.findByType(type).orElseThrow(
                () -> new MyEntityNotFoundException(type + " does not exist in the database.")
        );
    }
}
