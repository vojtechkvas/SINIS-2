package cz.cvut.fit.kvasvojt.sinis.modules.network.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Room;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Socket;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SocketRepository extends RecordableDeleteEntityJpaRepository<Socket, Long> {

    @Query("SELECT COUNT(e) > 0 FROM Socket e WHERE  " +
            " e.deletedAt IS  NULL  " +
            "AND e.room = :room " +
            "AND e.name = :name "
    )
    boolean existActiveSocket(Room room, String name);
}
