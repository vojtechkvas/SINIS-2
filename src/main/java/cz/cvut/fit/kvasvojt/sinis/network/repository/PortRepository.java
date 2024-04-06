package cz.cvut.fit.kvasvojt.sinis.network.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Port;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Socket;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Switch;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PortRepository extends RecordableDeleteEntityJpaRepository<Port, Long> {

    @Query("SELECT COUNT(e) > 0 FROM Port e WHERE " +
            "e.deletedAt IS NULL  " +
            " " +
            "AND e.switchEntity = :sw " +
            "AND e.name = :name")
    boolean existActivePortBySwitch(@Param("sw") Switch sw, @Param("name") String name);

    @Query("SELECT (e) FROM Port e WHERE " +
            "e.deletedAt IS NULL  " +
            " " +
            "AND e.switchEntity = :sw " +
            "AND e.name = :name")
    Optional<Port> findExistsPort(@Param("sw") Switch sw, @Param("name") String name);


    @Query("SELECT e FROM Port e WHERE  " +
            " e.deletedAt IS NULL  " +
            "   " +
            "AND e.socket = :socket   "
    )
    Optional<Port> findByActiveSocket(Socket socket);


    @Query("SELECT p FROM Port p   " +
            //     "JOIN FETCH p.switchEntity sw " +

            "WHERE p.deletedAt IS NULL  " +
            "   " +

            //     " AND sw.deletedAt IS NULL  " +
            //     "    " +

            "AND p.name = :portName   " +
            "AND  p.switchEntity.name = :switchName   "
    )
    Port findPortByNameAndSwitch(String portName, String switchName);
}
