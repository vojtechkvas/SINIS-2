package cz.cvut.fit.kvasvojt.sinis.modules.fitness.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.BlockAccessTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FitnessCardRepository extends MemberRecordJpaRepository<FitnessCard, Long> {

    @Query("SELECT card FROM FitnessCard card " +
            "JOIN  Member m ON card.member = m " +
            "JOIN  Membership ms ON ms.member = m " +
            "JOIN  MembershipType mt ON ms.membershipType = mt " +
            "JOIN BlockAccess ba ON ba.member = m " +

            "LEFT JOIN PaymentMembershipForgiveness pf ON pf.membership = ms " +
            "LEFT JOIN PaymentMapping pm  ON pm = ms.paymentMapping " +

            " WHERE ms.semester.startOfMappingPayment < CURRENT_TIMESTAMP " +
            "AND CURRENT_TIMESTAMP < ms.semester.endOfSemester " +
            "AND ms.membershipType.membershipTypeEnum = :membershipType " +

            "AND  " +
            "m.identityCheck = true " +
            "AND  " +

            "NOT( " +
            " ba.blockAccessType  = :blockAccessTypeEnum " +
            " AND CURRENT_TIMESTAMP < ba.blockedEnd " +
            " AND ba.deletedAt IS NULL  " +
            "  " +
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


            "AND card.deletedAt IS NULL  " +
            "AND mt.membershipTypeEnum = :membershipType "
    )
    Page<FitnessCard> findValidCard(Pageable pageable, @Param("membershipType") MembershipTypeEnum membershipTypeEnum, @Param("blockAccessTypeEnum") BlockAccessTypeEnum blockAccessTypeEnum);


    @Query("SELECT COUNT(e) > 0 FROM FitnessCard e WHERE  " +
            " e.cardPrint = :cardPrint " +
            "AND e.deletedAt IS  NULL"
    )
    boolean existsByCardPrint(String cardPrint);


    @Query("SELECT e FROM FitnessCard e WHERE  " +
            " e.member = :member " +
            " AND e.member IS NOT NULL " +
            "AND e.deletedAt IS  NULL  " +
            "   "
    )
    Optional<FitnessCard> findActiveCardByMember(Member member);

    Optional<FitnessCard> findByCardPrintAndDeletedAtIsNull(String cardPrint);

    @Query("SELECT COUNT(e) > 0 FROM FitnessCard e WHERE  " +
            " e.member = :member " +
            "AND e.deletedAt IS  NULL  " +
            "   "
    )
    boolean existsActiveCardByMember(Member member);

}
