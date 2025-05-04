package cz.cvut.fit.kvasvojt.sinis.modules.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Semester;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MembershipRepository extends RecordableEntityJpaRepository<Membership, Long> {
    Iterable<Membership> findByMemberId(Long idMember);


    @Query("SELECT ms FROM Membership ms " +
            "JOIN Member m ON ms.member = m " +


            "LEFT JOIN PaymentMembershipForgiveness pf ON pf.membership = ms " +
            "LEFT JOIN PaymentMapping pm ON pm = ms.paymentMapping " +

            " WHERE " +

            "((" +
            "pm IS  NULL " +
            "AND pf IS NOT NULL " +
            "AND pf.deletedAt IS NULL " +

            ") OR (" +
            "pf IS  NULL " +
            "AND pm  IS NOT NULL " +
            "AND pm.deletedAt IS NULL " +
            "))"
    )
    Iterable<Membership> findByMemberIdAndDeletedAtIsNull(Long idMember);


    @Query("SELECT COUNT(ms) > 0 FROM Membership ms " +
            "JOIN Member m ON ms.member = m " +
            "JOIN MembershipType mt ON ms.membershipType = mt " +

            "LEFT JOIN PaymentMembershipForgiveness pf ON pf.membership = ms " +
            "LEFT JOIN PaymentMapping pm ON pm = ms.paymentMapping " +

            "WHERE " +


            "(( " +
            "pm IS  NULL " +
            "AND pf IS NOT NULL " +
            "AND pf.deletedAt IS NULL " +

            ") OR (" +
            "pf IS  NULL " +
            "AND pm  IS NOT NULL " +
            "AND pm.deletedAt IS NULL " +
            ")) " +


            "AND mt = :membershipType " +
            "AND ms.semester = :semester " +
            "AND m = :member "
    )
    boolean existsMembership(@Param("semester") Semester semester,
                             @Param("membershipType") MembershipType membershipType,
                             @Param("member") Member member);

    MembershipType membershipType(MembershipType membershipType);
}
