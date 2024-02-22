package cz.cvut.fit.kvasvojt.sinis.network.repository;

import cz.cvut.fit.kvasvojt.sinis.network.domain.IpAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.net.InetAddress;
import java.util.Optional;

@Repository
public interface IpAddressRepository extends JpaRepository<IpAddress, Long> {

    /*
    @Query("SELECT e FROM BlockDevice e WHERE  " +
            " e.device.member.idMember = :memberId "

    )
    List<BlockDevice> findByMemberId(Long memberId);

    @Query("SELECT e FROM BlockDevice e WHERE  " +
            " e.device.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<BlockDevice> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM BlockDevice e WHERE  " +
            " e.device.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<BlockDevice> findByMemberIdNotDeleted(Long memberId);

     */

    @Query(value = "INSERT INTO ip_address (ipv4) " +
            "VALUES ( CAST(:ipv4 AS inet) ) " +
            "RETURNING *", nativeQuery = true)
    IpAddress insertIpAddress(@Param("ipv4") InetAddress ipv4);


    @Query(value = "SELECT * FROM ip_address " +
            "WHERE ipv4 = CAST(:ipv4 AS inet)", nativeQuery = true)
    Optional<IpAddress> findByIPv4CAST(@Param("ipv4") InetAddress ipv4);

    @Query(value = "SELECT * FROM ip_address " +
            "WHERE ipv4 = :ipv4", nativeQuery = true)
    Optional<IpAddress> findByIPv4(@Param("ipv4") InetAddress ipv4);

}
