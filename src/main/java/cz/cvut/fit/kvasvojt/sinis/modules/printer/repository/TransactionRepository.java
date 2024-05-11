package cz.cvut.fit.kvasvojt.sinis.modules.printer.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Transaction;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends MemberRecordJpaRepository<Transaction, Long> {

    @Query("SELECT new cz.cvut.fit.kvasvojt.sinis.modules.printer.repository.TransactionSums(SUM(e.credit), SUM(e.bonusCredit)) " +
            "FROM Transaction e " +
            "WHERE  " +
            " e.member = :member " +
            "AND e.deletedAt IS  NULL  "
    )
    TransactionSums findBalanceOfMember(Member member);

    @Query("SELECT e FROM Transaction e WHERE  " +
            " e.paymentMapping = :paymentMapping " +
            "AND e.deletedAt IS  NULL  "
    )
    List<Transaction> findByPaymentMappingNotDeleted(PaymentMapping paymentMapping);

    boolean existsByPaymentMappingAndDeletedAtIsNull(PaymentMapping paymentMapping);
}
