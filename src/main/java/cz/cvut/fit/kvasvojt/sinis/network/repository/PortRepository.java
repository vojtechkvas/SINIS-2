package cz.cvut.fit.kvasvojt.sinis.network.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Port;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Socket;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Switch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PortRepository extends MyInterfaceDeleteJpaRepository<Port, Long> {

    @Query("SELECT e FROM Port e WHERE  " +
            " e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<Port> findDeleted();

    @Query("SELECT e FROM Port e WHERE  " +
            " e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<Port> findNotDeleted();

    @Query("SELECT COUNT(e) > 0 FROM Port e WHERE " +
            "e.deletedAt IS NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS NULL " +
            "AND e.switchEntity = :sw " +
            "AND e.name = :name")
    boolean existActivePortBySwitch(@Param("sw") Switch sw, @Param("name") String name);

    @Query("SELECT (e) FROM Port e WHERE " +
            "e.deletedAt IS NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS NULL " +
            "AND e.switchEntity = :sw " +
            "AND e.name = :name")
    Optional<Port> findExistsPort(@Param("sw") Switch sw, @Param("name") String name);


    @Query("SELECT e FROM Port e WHERE  " +
            " e.deletedAt IS NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   " +
            "AND e.socket = :socket   "
    )
    Optional<Port> findByActiveSocket(Socket socket);


    @Query("SELECT p FROM Port p   " +
       //     "JOIN FETCH p.switchEntity sw " +

            "WHERE p.deletedAt IS NULL AND p.deletedBy IS NULL " +
            "AND p.deletedComment IS  NULL   " +

       //     " AND sw.deletedAt IS NULL AND sw.deletedBy IS NULL " +
       //     " AND sw.deletedComment IS  NULL   " +

            "AND p.name = :portName   "+
            "AND  p.switchEntity.name = :switchName   "
    )
   Port   findPortByNameAndSwitch(String portName, String switchName);
}
