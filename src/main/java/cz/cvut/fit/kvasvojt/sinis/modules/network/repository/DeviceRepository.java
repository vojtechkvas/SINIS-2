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
            "JOIN Member m ON d.member.idMember = m.idMember " +
            "LEFT JOIN Membership ms ON ms.member.idMember = m.idMember " +
            "LEFT JOIN Semester sem ON ms.semester.idSemester = sem.idSemester " +
            "LEFT JOIN MembershipType mt ON ms.membershipType.idMembershipType = mt.idMembershipType " +
            "LEFT JOIN PaymentMembershipForgiveness pf ON pf.membership.idMembership = ms.idMembership " +
            "LEFT JOIN PaymentMapping pm ON  ms.paymentMapping.idPaymentMapping = pm.idPaymentMapping " +
            "LEFT JOIN BlockAccess ba ON ba.member.idMember = m.idMember  " +
            "LEFT JOIN BlockDevice bd ON bd.device.idDevice = d.idDevice " +

            // free internet
            "WHERE " +
            "((( m.identityCheck = true AND " +
            " (DATEDIFF(day, m.identityCheckAt, CURRENT_TIMESTAMP)" +
            "   < :freeIdentityCheck)) " +
            " OR (DATEDIFF(day, m.createdAt, CURRENT_TIMESTAMP)" +
            "   < :freePreRegistration)) "

            +

            // has valid membership and payment is not deleted
            " OR ( ms IS NOT NULL AND mt IS NOT NULL AND m.identityCheck = true AND  " +
            "  sem.startOfSemester < CURRENT_TIMESTAMP " +
            "  AND CURRENT_TIMESTAMP < sem.endOfSemester " +
            "  AND mt.membershipTypeEnum = :membershipType " +
            "  AND " +
            "   (( " +
            "    pm IS  NULL " +
            "    AND pf IS NOT NULL " +
            "    AND pf.deletedAt IS NULL " +

            "    ) OR (" +
            "    pf IS  NULL " +
            "    AND pm  IS NOT NULL " +
            "    AND pm.deletedAt IS NULL " +
            "))))"

            +


            // access is NOT blocked
            " AND ( ba IS NULL OR " +
            "   NOT( ba.blockAccessType = :blockAccessTypeEnum " +
            "       AND CURRENT_TIMESTAMP < ba.blockedEnd AND ba.deletedAt IS NULL )" +
            ")  " +


            // device is NOT blocked
            " AND ( bd IS NULL OR " +
            "   NOT ( CURRENT_TIMESTAMP < bd.blockedEnd AND bd.deletedAt IS NULL )  " +
            ")  " +

            "AND d.deletedAt IS NULL  "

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







