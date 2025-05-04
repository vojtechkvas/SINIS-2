package cz.cvut.fit.kvasvojt.sinis.modules.session.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.session.domain.Session;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface SessionRepository extends RecordableEntityJpaRepository<Session, Long> {

    @Query("SELECT e FROM Session e WHERE  " +
            " e.device.member.idMember = :idMember "
    )
    Iterable<Session> findByMemberId(Long idMember);


    Iterable<Session> findByDeviceId(Long idMember);


    @Query("SELECT s FROM Session s " +
            "LEFT JOIN s.device d ON s.device.idDevice = d.idDevice " +
            "LEFT JOIN d.member m ON d.member.idMember = m.idMember " +
            "WHERE " +
            "(:idMember IS NULL OR m.idMember = :idMember) " +
            "AND (:deviceId IS NULL OR d.idDevice = :deviceId) " +
            "AND ( s.sessionStart >= :sessionStart) " +
            "AND ( s.sessionStop <= :sessionStop) " +
            "AND (:macAddress IS NULL OR s.macAddress = :macAddress) " +
            "AND (:sessionId = -1 OR s.sessionId = :sessionId)"
    )
    Page<Session> findFiltered(
            Pageable pageable,
            @Param("idMember") Long idMember,
            @Param("deviceId") Long deviceId,
            @Param("sessionStart") LocalDateTime sessionStart,
            @Param("sessionStop") LocalDateTime sessionStop,
            @Param("macAddress") String macAddress,
            @Param("sessionId") int sessionId

    );
}
