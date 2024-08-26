package cz.cvut.fit.kvasvojt.sinis.modules.network.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Switch;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SwitchRepository extends RecordableDeleteEntityJpaRepository<Switch, Long> {

    @Query("SELECT COUNT(e) > 0 FROM Switch e WHERE  " +
            " e.deletedAt IS  NULL  " +
            " " +
            "AND e.name = :name "
    )
    boolean existActiveSwitch(String name);
}
