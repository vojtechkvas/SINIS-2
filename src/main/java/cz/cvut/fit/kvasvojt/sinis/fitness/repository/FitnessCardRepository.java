package cz.cvut.fit.kvasvojt.sinis.fitness.repository;

import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FitnessCardRepository extends JpaRepository<FitnessCard, Long> {
    @Query("SELECT e FROM FitnessCard e WHERE  " +
            " e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL "

    )
    List<FitnessCard> findDeleted();


    @Query("SELECT e FROM FitnessCard e " +
            "JOIN Membership ms ON e.member = ms.member " +
            "JOIN BlockMembership bms ON bms.member = e.member " +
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

            "AND (" +
            "(" +
            "ms.paymentMembershipForgiveness IS NULL AND ms.paymentMapping IS NOT NULL" +
            " AND ms.paymentMapping.deletedAt IS NULL" +
            ") OR (" +

            "ms.paymentMapping IS NULL AND ms.paymentMembershipForgiveness IS NOT NULL" +
            " AND ms.paymentMembershipForgiveness.deletedAt IS NULL" +

            "))" +


            "AND e.deletedAt IS NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS NULL "
    )
    List<FitnessCard> findValidCard(@Param("membershipType") MembershipTypeEnum membershipType);

    ;

    @Query("SELECT e FROM FitnessCard e WHERE  " +
            " e.deletedAt IS NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS NULL "
    )
    List<FitnessCard> findNotDeleted();

    List<FitnessCard> findByMemberId(Long memberId);

    @Query("SELECT e FROM FitnessCard e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<FitnessCard> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM FitnessCard e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<FitnessCard> findByMemberIdNotDeleted(Long memberId);

    @Query("SELECT COUNT(e) > 0 FROM FitnessCard e WHERE  " +
            " e.cardPrint = :cardPrint " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    boolean existsByCardPrint(String cardPrint);


    @Query("SELECT e FROM FitnessCard e WHERE  " +
            " e.member = :member " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    Optional<FitnessCard> findActiveCardByMember(Member member);

    Optional<FitnessCard> findByCardPrint(String cardPrint);
}
