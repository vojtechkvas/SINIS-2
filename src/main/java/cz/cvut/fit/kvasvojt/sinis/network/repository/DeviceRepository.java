package cz.cvut.fit.kvasvojt.sinis.network.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.net.InetAddress;
import java.util.List;

@Repository
public interface DeviceRepository extends MyInterfaceDeleteJpaRepository<Device, Long> {
    List<Device> findByMemberId(Long memberId);

    @Query("SELECT e FROM Device e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL  " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<Device> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM Device e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL  " +
            "AND e.deletedComment IS  NULL   "
    )
    List<Device> findByMemberIdNotDeleted(Long memberId);

    @Query("SELECT d FROM Device d " +

            "JOIN BlockDevice bd ON bd.device = d " +
            "LEFT JOIN Membership ms ON d.member = ms.member " +
            "JOIN BlockMembership bms ON bms.member = d.member " +
            "JOIN  Member member ON    d.member = member " +
            "JOIN  MembershipType mt ON    ms.membershipType = mt " +
            "LEFT JOIN  PaymentMembershipForgiveness pf  ON    pf.membership = ms " +
            "LEFT JOIN  PaymentMapping pm  ON    pm = ms.paymentMapping " +


            "WHERE  " +
            "  ms.semester.startOfMappingPayment < CURRENT_TIMESTAMP " +
            "AND CURRENT_TIMESTAMP < ms.semester.endOfSemester " +
            "AND ms.membershipType.membershipType = :membershipType " +

            "AND " +

            "NOT( " +
            " bms.membershipType.membershipType = :membershipType " +
            "AND   CURRENT_TIMESTAMP < bms.blockedEnd " +
            "AND bms.deletedAt IS NULL " +
            "AND bms.deletedComment IS NULL  " +
            ")" +


            "AND member.identityCheck = true " +

            "AND ( " +


            " (   DATEDIFF(day, member.identityCheckAt, CURRENT_DATE()) < 10 )" +
             " OR " +
            "( " +
            "pm IS  NULL " +
            "AND pf IS NOT NULL " +
            "AND pf.deletedAt IS NULL " +

            ") OR (" +
            "pf IS  NULL " +
            "AND pm  IS NOT NULL " +
            "AND pm.deletedAt IS NULL " +
            "))" +


            "AND  NOT ( CURRENT_TIMESTAMP < bd.blockedEnd " +
            "AND bd.deletedAt IS NULL  " +
            "AND bd.deletedComment IS NULL ) " +

            "AND d.deletedAt IS NULL  " +
            "AND d.deletedComment IS NULL "
    )
    List<Device> findValid(@Param("membershipType") MembershipTypeEnum membershipType);



    @Query(value = "SELECT COUNT(d.id_device) > 0 " +
            "FROM device d " +
            "WHERE d.mac_address = ?   " +
            "AND d.deleted_at IS  NULL AND d.deleted_by IS  NULL " +
            "AND d.deleted_comment IS  NULL "
            , nativeQuery = true)
    boolean existsMacAddress(String macAddress);


    @Query(value = "SELECT d.id_device " +

            "FROM device d " +
            " JOIN ip_address ip ON d.id_ip_address = ip.id_ip_address " +


            "WHERE d.mac_address = ?1 " +

            "AND ip.ipv4 = ?2  " +
            "AND d.ipv6 = ?3  " +

            "AND d.deleted_at IS NULL AND d.deleted_by IS NULL " +
            "AND d.deleted_comment IS NULL ", nativeQuery = true)
    Long findDeviceByMacAndIpv4AndIpv6(@Param("macAddress") String macAddress, @Param("ipv4") InetAddress ipv4, @Param("ipv6") InetAddress ipv6);

    Iterable<Device> findByMemberIdAndDeletedAtIsNull(Long memberId);

    @Query(value = "SELECT COUNT(d.idDevice) > 0 " +
            "FROM Device d " +
            "WHERE d.ipv6 = :ipv6 " +
            "AND d.deletedAt IS  NULL " +
            "AND d.deletedComment IS  NULL "
    )
    boolean existsByIpv6(InetAddress ipv6);

    @Query(value = "SELECT COUNT(d.idDevice) > 0 " +
            "FROM Device d " +
            "JOIN IpAddress ip ON d.ipAddress = ip " +
            "WHERE ip.ipv4 = :ipv4 " +
            "AND d.deletedAt IS  NULL  " +
            "AND d.deletedComment IS  NULL "
    )
    boolean existsByIpv4(InetAddress ipv4);
}







