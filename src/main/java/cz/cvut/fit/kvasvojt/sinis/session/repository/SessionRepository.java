package cz.cvut.fit.kvasvojt.sinis.session.repository;

import cz.cvut.fit.kvasvojt.sinis.session.domain.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {


    @Query(value = "INSERT INTO session" +
            " (created_at, created_by, created_comment, " +

            "session_start, session_stop, mac_address, radius, " +
            "ipv4, ipv6, id_device, id_port) " +

            "VALUES " +

            "(" +
            ":createdAt, " +
            ":createdBy, " +
            ":createdComment, " +
            ":sessionStart, " +
            ":sessionStop, " +
            "CAST(:macAddress AS macaddr), " +
            ":radius, " +
            ":ipv4, " +
            ":ipv6, " +
            ":id_device, " +
            ":id_port " +

            " ) " +
            "RETURNING *", nativeQuery = true)
    Optional<Session> insertSession(
            @Param("createdAt") LocalDateTime createdAt,
            @Param("createdBy") Long createdBy,
            @Param("createdComment") String createdComment,
            @Param("sessionStart") LocalDateTime sessionStart,
            @Param("sessionStop") LocalDateTime sessionStop,
            @Param("macAddress") String macAddress,
            @Param("radius") Integer radius,
            @Param("ipv4") InetAddress ipv4,
            @Param("ipv6") InetAddress ipv6,
            @Param("id_device") Long id_device,
            @Param("id_port") Long id_port
    );
    /**/

    @Query("SELECT e FROM Session e WHERE  " +
            " e.device.member.idMember = :memberId "
    )
    Iterable<Session> findByMemberId(Long memberId);


    Iterable<Session> findByDeviceId(Long memberId);



    @Query(value = "SELECT s.* FROM session s " +
            "LEFT JOIN device d ON s.id_device = d.id_device " +
            "LEFT JOIN member m ON d.id_member = m.id_member " +
            "WHERE " +
            "(:memberId IS NULL OR (  m.id_member = :memberId) )" +


            "AND (:deviceId IS NULL OR d.id_device = :deviceId) " +
            "AND ( s.session_start >= :sessionStart) " +
            //         "  :sessionStop IS NULL OR
            "AND ( s.session_stop <= :sessionStop) " +
            "AND (:macAddress IS NULL OR s.mac_address = CAST(:macAddress AS macaddr)) " +

            "AND (:radius = -1 OR s.radius = :radius) " +
            "AND ( s.ipv4 = :ipv4Address) " +
            //      :ipv6Address IS NULL OR
            "AND ( s.ipv6 = :ipv6Address )"

            , nativeQuery = true
    )
    Collection<Session> findFiltered(
            @Param("memberId") Long memberId,
            @Param("deviceId") Long deviceId,
            @Param("sessionStart") LocalDateTime sessionStart,
            @Param("sessionStop") LocalDateTime sessionStop,
            @Param("macAddress") String macAddress,
            @Param("radius") int radius,
            @Param("ipv4Address") InetAddress ipv4Address,
            @Param("ipv6Address") InetAddress ipv6Address
    );
}
