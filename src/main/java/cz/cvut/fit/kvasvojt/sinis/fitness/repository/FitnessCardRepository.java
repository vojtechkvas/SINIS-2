package cz.cvut.fit.kvasvojt.sinis.fitness.repository;

import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FitnessCardRepository extends MyInterfaceDeleteJpaRepository<FitnessCard, Long> {
    @Query("SELECT e FROM FitnessCard e WHERE  " +
            " e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL "

    )
    List<FitnessCard> findDeleted();


    @Query("SELECT card FROM FitnessCard card " +
            "JOIN  Member m ON    card.member = m " +
            "JOIN  Membership ms ON    ms.member = m " +
            "JOIN  MembershipType mt ON    ms.membershipType = mt " +
            "JOIN BlockMembership bms ON bms.member = m " +

            "LEFT JOIN  PaymentMembershipForgiveness pf  ON    pf.membership = ms " +
            "LEFT JOIN  PaymentMapping pm  ON    pm = ms.paymentMapping " +

            "WHERE " +

            "  ms.semester.startOfMappingPayment < CURRENT_TIMESTAMP " +
            "AND CURRENT_TIMESTAMP < ms.semester.endOfSemester " +
            "AND ms.membershipType.membershipType = :membershipType " +

            "AND  " +
            "m.identityCheck = true " +
            "AND  " +


            "NOT( " +
            " bms.membershipType.membershipType = :membershipType " +
            "AND   CURRENT_TIMESTAMP < bms.blockedEnd " +
            "AND bms.deletedAt IS NULL AND bms.deletedBy IS NULL " +
            "AND bms.deletedComment IS NULL  " +
            ")" +

            "AND  " +

            "((" +
            "pm IS  NULL " +
            "AND pf IS NOT NULL " +
            "AND pf.deletedAt IS NULL " +

            ") OR (" +
            "pf IS  NULL " +
            "AND pm  IS NOT NULL " +
            "AND pm.deletedAt IS NULL " +
            "))" +


            "AND card.deletedAt IS NULL AND card.deletedBy IS NULL " +
            "AND card.deletedComment IS NULL " +

            "AND mt.membershipType = :membershipType "
    )
    List<FitnessCard> findValidCard(@Param("membershipType") MembershipTypeEnum membershipType);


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

    @Query("SELECT COUNT(e) > 0 FROM FitnessCard e WHERE  " +
            " e.member = :member " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    boolean existsActiveCardByMember(Member member);

    Iterable<FitnessCard> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
