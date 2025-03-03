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

    @Query("SELECT c FROM FitnessCard c " +


            "JOIN Member m ON c.member.idMember = m.idMember " +
            "LEFT JOIN Membership ms ON c.member.idMember = ms.member.idMember " +
            "LEFT JOIN Semester sem ON ms.semester.idSemester = sem.idSemester " +
            "LEFT JOIN MembershipType mt ON ms.membershipType.idMembershipType = mt.idMembershipType " +
            "LEFT JOIN PaymentMembershipForgiveness pf ON pf.membership.idMembership = ms.idMembership " +
            "LEFT JOIN PaymentMapping pm ON pm.idPaymentMapping = ms.paymentMapping.idPaymentMapping " +
            "LEFT JOIN BlockAccess ba ON ba.member.idMember = c.member.idMember  " +



            // has valid membership and payment is not deleted
            " WHERE ( ms IS NOT NULL AND mt IS NOT NULL AND m.identityCheck = true AND  " +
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
            ")))"+



            // access is NOT blocked
            " AND ( ba IS NULL OR " +
            "   NOT( ba.blockAccessType = :blockAccessTypeEnum " +
            "       AND CURRENT_TIMESTAMP < ba.blockedEnd AND ba.deletedAt IS NULL )" +
            ")  " +


            "AND m.identityCheck = true " +
            "AND c.deletedAt IS NULL  "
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
