package cz.cvut.fit.kvasvojt.sinis.modules.stuff.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.enums.StuffTypeEnum;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface StuffRepository extends IdJpaRepository<Stuff, Long> {
    Optional<Stuff> findByType(StuffTypeEnum type);
}
