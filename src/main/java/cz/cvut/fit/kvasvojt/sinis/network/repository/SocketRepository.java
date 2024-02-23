package cz.cvut.fit.kvasvojt.sinis.network.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Room;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Socket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SocketRepository extends MyInterfaceDeleteJpaRepository<Socket, Long> {

    @Query("SELECT e FROM Socket e WHERE  " +
            " e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<Socket> findDeleted();

    @Query("SELECT e FROM Socket e WHERE  " +
            " e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<Socket> findNotDeleted();

    @Query("SELECT e FROM Socket e WHERE  " +
            " e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.room = :room " +
            "AND e.name = :name "
    )
    boolean existActiveSocket(Room room, String name);
}
