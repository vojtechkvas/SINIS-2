package cz.cvut.fit.kvasvojt.sinis.modules.network.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Room;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.IpPool;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Socket;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface IpPoolRepository extends RecordableDeleteEntityJpaRepository<IpPool, Long> {

    @Query("SELECT COUNT(e) > 0 FROM IpPool e WHERE  " +
            " e.deletedAt IS  NULL  " +
            "AND e.name = :name "
    )
     boolean existActiveIpPool(String name);
}
