package cz.cvut.fit.kvasvojt.sinis.modules.stuff.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.enums.StuffTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.repository.StuffRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class StuffService extends AbstractService<Stuff> {
    private final StuffRepository stuffRepository;

    public StuffService(StuffRepository stuffRepository) {
        this.stuffRepository = stuffRepository;
    }

    @Override
    protected IdJpaRepository<Stuff, Long> getRepository() {
        return this.stuffRepository;
    }

    public Stuff getByType(StuffTypeEnum type) {
        return stuffRepository.findByType(type).orElseThrow(
                () -> new EntityNotFoundException(type + " does not exist in the database.")
        );
    }
}
