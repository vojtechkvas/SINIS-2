package cz.cvut.fit.kvasvojt.sinis.session.repository;

import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.network.domain.enums.DeviceTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.session.domain.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {
/*
    @Query("SELECT e FROM Session e WHERE  " +
            " e.device.member.idMember = :memberId "

    )
    List<Session> findByMemberId(Long memberId);

    @Query("SELECT e FROM Session e WHERE  " +
            " e.device.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<Session> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM Session e WHERE  " +
            " e.device.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<Session> findByMemberIdNotDeleted(Long memberId);
    */

    @Query(value = "INSERT INTO session" +
            " (created_at, created_by, created_comment, " +

            "session_start, session_stop, mac_address, radius, " +
            "ipv4, ipv6) " +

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
            ":ipv6 " +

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
            @Param("ipv6") InetAddress ipv6
    );

    /*

INSERT INTO session (
    session_start,
    session_stop,
    mac_address,
    radius,
    ipv4,
    ipv6
) VALUES (
    :sessionStart,
    :sessionStop,
    CAST(:macAddress AS macaddr),
    :radius,
    INET_ATON(:ipv4), -- Convert IPv4 address to integer form
    INET_ATON(:ipv6)  -- Convert IPv6 address to integer form
)


    * */
}
