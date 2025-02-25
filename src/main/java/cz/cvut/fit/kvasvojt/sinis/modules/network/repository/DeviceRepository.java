package cz.cvut.fit.kvasvojt.sinis.modules.network.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.BlockAccessTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.net.InetAddress;

@Repository
public interface DeviceRepository extends MemberRecordJpaRepository<Device, Long> {

    @Query("SELECT d FROM Device d " +
            "JOIN BlockDevice bd ON bd.device = d " +
            "LEFT JOIN Membership ms ON d.member = ms.member " +
            "JOIN BlockAccess ba ON ba.member = d.member " +
            "JOIN Member member ON d.member = member " +
            "JOIN MembershipType mt ON ms.membershipType = mt " +
            "LEFT JOIN PaymentMembershipForgiveness pf ON pf.membership = ms " +
            "LEFT JOIN PaymentMapping pm ON pm = ms.paymentMapping " +

            // free internet
            "WHERE " +
            "((( member.identityCheck = true AND " +
            " (DATEDIFF(day, member.identityCheckAt, CURRENT_TIMESTAMP)" +
            "   < :freeIdentityCheck)) " +
            " OR (DATEDIFF(day, member.createdAt, CURRENT_TIMESTAMP)" +
            "   < :freePreRegistration)) " +

            // has valid membership and payment is not deleted
            " OR ( " +
            "  ms.semester.startOfMappingPayment < CURRENT_TIMESTAMP " +
            "  AND CURRENT_TIMESTAMP < ms.semester.endOfSemester " +
            "  AND ms.membershipType.membershipTypeEnum = :membershipType " +
            "  AND " +
            "   (( " +
            "    pm IS  NULL " +
            "    AND pf IS NOT NULL " +
            "    AND pf.deletedAt IS NULL " +

            "    ) OR (" +
            "    pf IS  NULL " +
            "    AND pm  IS NOT NULL " +
            "    AND pm.deletedAt IS NULL " +
            "))))" +

            // is access not blocked
            " AND NOT( ba.blockAccessType = :blockAccessTypeEnum " +
            " AND CURRENT_TIMESTAMP < ba.blockedEnd AND ba.deletedAt IS NULL ) " +

            // is device not blocked
            "AND  NOT ( CURRENT_TIMESTAMP < bd.blockedEnd AND bd.deletedAt IS NULL ) " +
            "AND d.deletedAt IS NULL "
    )
    Page<Device> findValid(
            Pageable pageable,
            @Param("membershipType") MembershipTypeEnum membershipType,
            @Param("blockAccessTypeEnum") BlockAccessTypeEnum blockAccessTypeEnum,
            @Param("freePreRegistration") Integer freeInternetAccessAfterPreRegistration,
            @Param("freeIdentityCheck") Integer freeInternetAccessIdentityCheck
    );


    @Query("SELECT COUNT(d.idDevice) > 0 " +
            "FROM Device d " +
            "WHERE d.macAddress = :macAddress " +
            "AND d.deletedAt IS NULL"
    )
    boolean existsMacAddress(String macAddress);


    @Query("SELECT d.idDevice " +
            "FROM Device d " +
            " JOIN IpAddress ip ON d.ipAddress.idIpAddress = ip.idIpAddress " +
            "WHERE d.macAddress = :macAddress " +
            "AND ip.ipv4 = :ipv4  " +
            "AND d.ipv6Address = :ipv6  " +
            "AND d.deletedAt IS NULL ")
    Long findDeviceByMacAndIpv4AndIpv6(@Param("macAddress") String macAddress, @Param("ipv4") InetAddress ipv4, @Param("ipv6") InetAddress ipv6);

    Iterable<Device> findByMemberIdAndDeletedAtIsNull(Long idMember);

    @Query(value = "SELECT COUNT(d.idDevice) > 0 " +
            "FROM Device d " +
            "WHERE d.ipv6Address = :ipv6 " +
            "AND d.deletedAt IS  NULL "
    )
    boolean existsByIpv6(InetAddress ipv6);

    @Query(value = "SELECT COUNT(d.idDevice) > 0 " +
            "FROM Device d " +
            "JOIN IpAddress ip ON d.ipAddress = ip " +
            "WHERE ip.ipv4 = :ipv4 " +
            "AND d.deletedAt IS  NULL"
    )
    boolean existsByIpv4(InetAddress ipv4);

    @Query(value = "SELECT COUNT(d.idDevice)  " +
            "FROM Device d " +
            "WHERE d.member = :member " +
            "AND d.deletedAt IS  NULL"
    )
    int numberOfActiveDevices(Member member);

    Device findByMacAddressAndDeletedAtIsNull(String macAddress);
}







