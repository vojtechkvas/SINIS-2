package cz.cvut.fit.kvasvojt.sinis.network.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Switch;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SwitchRepository extends CreatedDeletedJpaRepository<Switch, Long> {

    @Query("SELECT e FROM Switch e WHERE  " +
            " e.deletedAt IS NOT NULL  " +
            "   "

    )
    Iterable<Switch> findDeleted();

    @Query("SELECT e FROM Switch e WHERE  " +
            " e.deletedAt IS  NULL  " +
            "   "
    )
    Iterable<Switch> findNotDeleted();

    @Query("SELECT COUNT(e) > 0 FROM Switch e WHERE  " +
            " e.deletedAt IS  NULL  " +
            " " +
            "AND e.name = :name "
    )
    boolean existActiveSwitch(String name);
}
