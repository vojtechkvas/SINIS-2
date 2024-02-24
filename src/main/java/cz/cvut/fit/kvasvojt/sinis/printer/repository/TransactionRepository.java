package cz.cvut.fit.kvasvojt.sinis.printer.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends MyInterfaceDeleteJpaRepository<Transaction, Long> {
    @Query("SELECT e FROM Transaction e WHERE  " +
            " e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<Transaction> findDeleted();

    @Query("SELECT e FROM Transaction e WHERE  " +
            " e.deletedAt IS NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<Transaction> findNotDeleted();

    List<Transaction> findByMemberId(Long memberId);

    @Query("SELECT e FROM Transaction e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<Transaction> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM Transaction e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<Transaction> findByMemberIdNotDeleted(Long memberId);

    @Query("SELECT new cz.cvut.fit.kvasvojt.sinis.printer.repository.TransactionSums(SUM(e.credit), SUM(e.bonusCredit)) " +
            "FROM Transaction e WHERE  " +
            " e.member = :member " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    TransactionSums findBalanceOfMember(Member member);

    @Query("SELECT e FROM Transaction e WHERE  " +
            " e.paymentMapping = :paymentMapping " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<Transaction> findByPaymentMappingNotDeleted(PaymentMapping paymentMapping);

    Iterable<Transaction> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
