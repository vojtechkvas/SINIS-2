package cz.cvut.fit.kvasvojt.sinis.modules.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface MembershipTypeRepository extends IdJpaRepository<MembershipType, Long> {
    Optional<MembershipType> findByMembershipTypeEnum(MembershipTypeEnum type);

    @Query("SELECT mt.membershipTypeEnum FROM MembershipType mt " +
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


            "AND m.semester = :semester " +
            "AND m.member = :member "
    )
    List<MembershipTypeEnum> findActiveMembershipTypes(
            @Param("member") Member member,
            @Param("semester") Semester semester
    );

    @Query("SELECT DISTINCT mt.membershipTypeEnum FROM MembershipType mt " +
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

    Optional<MembershipType> getMembershipTypeByMembershipTypeEnum(MembershipTypeEnum membershipTypeEnum);
}
