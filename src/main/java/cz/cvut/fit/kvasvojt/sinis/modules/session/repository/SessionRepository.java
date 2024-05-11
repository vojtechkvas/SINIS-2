package cz.cvut.fit.kvasvojt.sinis.modules.session.repository;

import cz.cvut.fit.kvasvojt.sinis.modules.session.domain.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Collection;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {

    @Query("SELECT e FROM Session e WHERE  " +
            " e.device.member.idMember = :idMember "
    )
    Iterable<Session> findByMemberId(Long idMember);


    Iterable<Session> findByDeviceId(Long idMember);

    @Query(value = "SELECT s.* FROM session s " +
            "LEFT JOIN device d ON s.id_device = d.id_device " +
            "LEFT JOIN member m ON d.id_member = m.id_member " +
            "WHERE " +
            "(:idMember IS NULL OR (m.id_member = :idMember)) " +
            "AND (:deviceId IS NULL OR d.id_device = :deviceId) " +
            "AND (:sessionStart = '' OR s.session_start >= :sessionStart) " +
            "AND (s.session_stop <= :sessionStop) " +
            "AND (:macAddress IS NULL OR s.mac_address = :macAddress ) " +
            "AND (:sessionId = -1 OR s.session_id = :sessionId) " +
            "AND (:ipv4Address IS NULL OR s.ipv4 = CAST(:ipv4Address AS inet) ) " +
            "AND (:ipv6Address IS NULL OR s.ipv6 = CAST(:ipv6Address AS inet) ) "

            , nativeQuery = true
    )
    Collection<Session> findFiltered(
            @Param("idMember") Long idMember,
            @Param("deviceId") Long deviceId,
            @Param("sessionStart") LocalDateTime sessionStart,
            @Param("sessionStop") LocalDateTime sessionStop,
            @Param("macAddress") String macAddress,
            @Param("sessionId") int sessionId,
            @Param("ipv4Address") String ipv4Address,
            @Param("ipv6Address") String ipv6Address

    );
}
