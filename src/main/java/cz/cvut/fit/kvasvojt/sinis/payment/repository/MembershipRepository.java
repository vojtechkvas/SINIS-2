package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Semester;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, Long> {
    List<Membership> findByMemberId(Long memberId);

    boolean existsByMemberAndMembershipTypeAndSemester(Member member, MembershipType membershipType, Semester semester);
/*
    @Query("SELECT e FROM Membership e WHERE e.paymentMapping.isDeleted = FALSE "

      //      "AND e.deletionRequestAt IS NULL AND e.deletionRequestBy IS NULL " +
     //       "AND e.deletionRequestComment IS NULL AND e.willBeDeleteAt IS NULL "
    )
    */

    // @Query("SELECT COUNT(e) > 0 FROM Membership e ")
    /*
    @Query("SELECT COUNT(e) > 0 FROM Membership e WHERE " +
            "e.paymentMapping.deletedAt IS NOT NULL AND  e.paymentMapping = :m.paymentMapping   " +
            "AND e.PaymentMembershipForgiveness IS NOT NULL AND  e.PaymentMembershipForgiveness = :m.PaymentMembershipForgiveness   " +
            "AND e.semester IS NOT NULL AND  e.semester = :m.semester   " +
            "AND e.membershipType IS NOT NULL AND  e.membershipType = :m.membershipType   " +
            "AND e.member IS NOT NULL AND  e.member = :m.member   " +
            " ")
    boolean existsMembership(Membership m);
*/


    /*

        @Query("SELECT COUNT(e) > 0 FROM Membership e WHERE " +
                "e.paymentMapping.deletedAt IS NULL " +
                "AND e.paymentMembershipForgiveness.deletedAt IS NULL " +
                "AND (e.paymentMapping = :m_paymentMapping OR :m_paymentMapping IS NULL)" +
                "AND (e.paymentMembershipForgiveness = :m_PaymentMembershipForgiveness OR :m_PaymentMembershipForgiveness IS NULL)" +
                "AND e.semester = :m_semester " +
                "AND e.membershipType = :m_membershipType " +
                "AND e.member = :m_member")
        boolean existsMembership(@Param("m_paymentMapping") PaymentMapping m_paymentMapping,
                                 @Param("m_PaymentMembershipForgiveness") PaymentMembershipForgiveness m_PaymentMembershipForgiveness,
                                 @Param("m_semester") Semester m_semester,
                                 @Param("m_membershipType") MembershipType m_membershipType,
                                 @Param("m_member") Member m_member);

    */

    //     "(e.paymentMapping IS NULL OR e.paymentMapping.deletedAt IS  NULL)" +
    //      "(e.paymentMapping IS NULL OR e.paymentMapping.deletedAt IS  NULL)" +
    //  "AND (e.paymentMembershipForgiveness IS NULL OR e.paymentMembershipForgiveness.deletedAt IS  NULL)" +


    /*
    @Query("SELECT COUNT(e) > 0 FROM Membership e WHERE " +


            " ((   " +

            "e.paymentMembershipForgiveness IS  NULL " +
            "AND e.paymentMapping.deletedAt IS NULL " +

            "AND e.semester = :m_semester " +
            "AND e.membershipType = :m_membershipType " +
            "AND e.member = :m_member "

            +
            " ) "
            +
            " OR ( " +

            "e.paymentMapping IS  NULL " +
            "AND e.paymentMembershipForgiveness IS NOT NULL " +
            "AND e.paymentMembershipForgiveness.deletedAt IS NULL " +

            "AND e.semester = :m_semester " +
            "AND e.membershipType = :m_membershipType " +
            "AND e.member = :m_member " +
            " ) )  "
    )
    boolean existsMembership(@Param("m_semester") Semester m_semester,
                             @Param("m_membershipType") MembershipType m_membershipType,
                             @Param("m_member") Member m_member);

*/


    @Query("SELECT COUNT(e) > 0 FROM Membership e WHERE " +


            "e.paymentMembershipForgiveness IS  NULL " +
            "AND e.paymentMapping.deletedAt IS NULL " +

            "AND e.semester = :m_semester " +
            "AND e.membershipType = :m_membershipType " +
            "AND e.member = :m_member "


    )
    boolean existsMembershipPaymentMembershipForgivenessIsNull(@Param("m_semester") Semester m_semester,
                                                               @Param("m_membershipType") MembershipType m_membershipType,
                                                               @Param("m_member") Member m_member);


    @Query("SELECT COUNT(e) > 0 FROM Membership e WHERE " +


            "e.paymentMapping IS  NULL " +
            "AND e.paymentMembershipForgiveness IS NOT NULL " +
            "AND e.paymentMembershipForgiveness.deletedAt IS NULL " +

            "AND e.semester = :m_semester " +
            "AND e.membershipType = :m_membershipType " +
            "AND e.member = :m_member "
    )
    boolean existsMembershipPaymentMappingIsNull(@Param("m_semester") Semester m_semester,
                                                 @Param("m_membershipType") MembershipType m_membershipType,
                                                 @Param("m_member") Member m_member);


}
