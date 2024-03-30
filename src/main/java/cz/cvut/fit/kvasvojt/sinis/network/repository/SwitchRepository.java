package cz.cvut.fit.kvasvojt.sinis.network.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Switch;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SwitchRepository extends CreatedDeletedJpaRepository<Switch, Long> {

    @Query("SELECT COUNT(e) > 0 FROM Switch e WHERE  " +
            " e.deletedAt IS  NULL  " +
            " " +
            "AND e.name = :name "
    )
    boolean existActiveSwitch(String name);
}
