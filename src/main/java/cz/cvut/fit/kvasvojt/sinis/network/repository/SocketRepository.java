package cz.cvut.fit.kvasvojt.sinis.network.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Room;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Socket;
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
