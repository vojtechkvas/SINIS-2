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


    @Query("SELECT card FROM FitnessCard card " +
            "JOIN  Member member ON    card.member = member " +
            "JOIN  Membership m ON    m.member = member " +
            "JOIN  MembershipType mt ON    m.membershipType = mt " +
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
}
