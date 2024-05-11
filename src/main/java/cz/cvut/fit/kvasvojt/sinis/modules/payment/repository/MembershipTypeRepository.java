package cz.cvut.fit.kvasvojt.sinis.modules.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType, Long> {
    Optional<MembershipType> findByMembershipType(MembershipTypeEnum type);

    @Query("SELECT mt.membershipType FROM MembershipType mt " +
            "JOIN  Membership m ON    m.membershipType = mt " +
            "LEFT JOIN  PaymentMembershipForgiveness pf  ON    pf.membership = m " +
            "LEFT JOIN  PaymentMapping pm  ON    pm = m.paymentMapping " +

            "WHERE " +


            "((" +
            "pm IS  NULL " +
            "AND pf IS NOT NULL " +
            "AND pf.deletedAt IS NULL " +

            ") OR (" +
            "pf IS  NULL " +
            "AND pm  IS NOT NULL " +
            "AND pm.deletedAt IS NULL " +
            "))" +


            "AND m.semester = :m_semester " +
            "AND m.member = :m_member "
    )
    List<MembershipTypeEnum> findActiveMembershipTypes(
            @Param("m_member") Member m_member,
            @Param("m_semester") Semester m_semester
    );

    @Query("SELECT DISTINCT mt.membershipType FROM MembershipType mt " +
            "JOIN Membership ms ON ms.membershipType = mt " +
            "JOIN Member m ON ms.member = m " +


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


            "AND ms.semester.startOfSemester <= CURRENT_TIMESTAMP " +
            "AND  CURRENT_TIMESTAMP <= ms.semester.endOfSemester  " +

            "AND m = :member " +
            "AND m.deletionRequestAt IS NULL "
    )
    List<MembershipTypeEnum> findCurrentValidMemberships(Member member);
}
