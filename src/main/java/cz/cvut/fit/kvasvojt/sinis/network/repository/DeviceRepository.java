package cz.cvut.fit.kvasvojt.sinis.network.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.network.domain.IpAddress;
import cz.cvut.fit.kvasvojt.sinis.network.domain.enums.DeviceTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceRepository extends MyInterfaceDeleteJpaRepository<Device, Long> {
    List<Device> findByMemberId(Long memberId);

    @Query("SELECT e FROM Device e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<Device> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM Device e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<Device> findByMemberIdNotDeleted(Long memberId);

    @Query("SELECT d FROM Device d " +

            "JOIN BlockDevice bd ON bd.device = d " +
            "JOIN Membership ms ON d.member = ms.member " +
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
            "AND bms.deletedAt IS NULL AND bms.deletedBy IS NULL " +
            "AND bms.deletedComment IS NULL  " +
            ")" +


            "AND " +

            "((" +
            "pm IS  NULL " +
            "AND pf IS NOT NULL " +
            "AND pf.deletedAt IS NULL " +

            ") OR (" +
            "pf IS  NULL " +
            "AND pm  IS NOT NULL " +
            "AND pm.deletedAt IS NULL " +
            "))" +


            "AND  NOT ( CURRENT_TIMESTAMP < bd.blockedEnd " +
            "AND bd.deletedAt IS NULL AND bd.deletedBy IS NULL " +
            "AND bd.deletedComment IS NULL ) " +

            "AND d.deletedAt IS NULL AND d.deletedBy IS NULL " +
            "AND d.deletedComment IS NULL "
    )
    List<Device> findValid(@Param("membershipType") MembershipTypeEnum membershipType);
/*
    @Query("SELECT COUNT(e) > 0 FROM Device e WHERE  " +
            " cast(e.macAddress as text) = :macAddress " +
            "AND e.deletedAt IS NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    boolean existsByMacAddress(String macAddress);
*/

    // @Query(value = "INSERT INTO device (created_at, created_by, created_comment, deleted_at, deleted_by, deleted_comment, description, dns, enable_ip6, last_activity, mac_address, id_member, type) VALUES (:createdAt, :createdBy, :createdComment, :deletedAt, :deletedBy, :deletedComment, :description, :dns, :enableIp6, :lastActivity, CAST(:macAddress AS macaddr), :idMember, :type)", nativeQuery = true)
    //   void insertDevice(@Param("createdAt") LocalDateTime createdAt, @Param("createdBy") String createdBy, @Param("createdComment") String createdComment, @Param("deletedAt") LocalDateTime deletedAt, @Param("deletedBy") String deletedBy, @Param("deletedComment") String deletedComment, @Param("description") String description, @Param("dns") String dns, @Param("enableIp6") boolean enableIp6, @Param("lastActivity") LocalDateTime lastActivity, @Param("macAddress") String macAddress, @Param("idMember") Long idMember, @Param("type") String type);

/*
    @Query(value = "INSERT INTO device (created_at, created_by, created_comment, description, dns, enable_ip6, last_activity, mac_address, id_member, type) VALUES (:createdAt, :createdBy, :createdComment, :description, :dns, :enableIp6, :lastActivity, CAST(:macAddress AS macaddr), :idMember, :type) RETURNING *", nativeQuery = true)
    Device insertDevice(@Param("createdAt") LocalDateTime createdAt, @Param("createdBy") Long createdBy, @Param("createdComment") String createdComment, @Param("description") String description, @Param("dns") String dns, @Param("enableIp6") boolean enableIp6, @Param("lastActivity") LocalDateTime lastActivity, @Param("macAddress") String macAddress, @Param("idMember") Long idMember, @Param("type") DeviceTypeEnum type);
*/

    @Query(value = "INSERT INTO device (created_at, created_by, created_comment, description, dns, enable_ip6, last_activity, mac_address, id_member, type, ipv6, id_ip_address) " +
            "VALUES (:createdAt, :createdBy, :createdComment, :description, :dns, :enableIp6, :lastActivity, CAST(:macAddress AS macaddr), :idMember, :type, CAST(:ipv6 AS inet), :id_ip_address ) " +
            "RETURNING *", nativeQuery = true)
    Optional<Device> insertDevice(@Param("createdAt") LocalDateTime createdAt,
                                  @Param("createdBy") Long createdBy,
                                  @Param("createdComment") String createdComment,
                                  @Param("description") String description,
                                  @Param("dns") InetAddress dns,
                                  @Param("enableIp6") boolean enableIp6,
                                  @Param("lastActivity") LocalDateTime lastActivity,
                                  @Param("macAddress") String macAddress,
                                  @Param("idMember") Long idMember,
                                  @Param("type") DeviceTypeEnum type,
                                  @Param("ipv6") InetAddress ipv6,
                                  @Param("id_ip_address") Long id_ip_address
    );


    @Query(value = "UPDATE device SET " +
            "deleted_at =  :deletedAt, " +
            "deleted_by = :deletedBy, " +
            "deleted_comment = :deletedComment " +
            "WHERE device.id_device = :idDevice " +
            "RETURNING *", nativeQuery = true)
    Device delete(@Param("idDevice") Long idDevice,
                  @Param("deletedAt") LocalDateTime deletedAt,
                  @Param("deletedBy") Long deletedBy,
                  @Param("deletedComment") String deletedComment
    );

    @Query(value = "SELECT COUNT(d.id_device) > 0 " +
            "FROM device d " +
            "WHERE d.mac_address = CAST(? AS macaddr) " +
            "AND d.deleted_at IS  NULL AND d.deleted_by IS  NULL " +
            "AND d.deleted_comment IS  NULL "
            , nativeQuery = true)
    boolean existsMacAddress(String macAddress);

    @Query(value = "SELECT d " +
            "FROM device d " +
            " JOIN ip_address ip ON d.id_ip_address = ip_address.id_ip_address" +
            "WHERE d.mac_address = CAST(:macAddress AS macaddr) " +
            "WHERE d.ipv6 = :ipv6 " +
            "WHERE ip.ipv4 = :ipv4 " +
            "AND d.deleted_at IS  NULL AND d.deleted_by IS  NULL " +
            "AND d.deleted_comment IS  NULL "
            , nativeQuery = true)
    Device findDeviceByMacAndIpv4AndIpv6(String macAddress, InetAddress ipv4, InetAddress ipv6);
}







