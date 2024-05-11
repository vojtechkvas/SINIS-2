package cz.cvut.fit.kvasvojt.sinis.modules.printer.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.business.exception.PrinterTransactionBalanceException;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Transaction;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.repository.TransactionRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.repository.TransactionSums;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService extends AbstractMemberService<Transaction> {

    private final TransactionRepository transactionRepository;


    public TransactionService(TransactionRepository transactionRepository) {

        this.transactionRepository = transactionRepository;
    }


    public TransactionSums getBalanceOfMember(Member member) {
        return transactionRepository.findBalanceOfMember(member);
    }

    @Override
    protected MemberRecordJpaRepository<Transaction, Long> getRepository() {
        return this.transactionRepository;
    }


    @Override
    public Transaction create(Transaction e) {

        if (e.getPaymentMapping() != null && transactionRepository.existsByPaymentMappingAndDeletedAtIsNull(e.getPaymentMapping())) {
            throw new AttributeOfEntityTakenException("Transaction already exist with this PaymentMapping.");
        }

        TransactionSums transactionSums = getBalanceOfMember(e.getMember());

        if (transactionSums.getCreditSum() + e.getCredit() < 0) {
            throw new PrinterTransactionBalanceException("Not enough credit: " + transactionSums.getCreditSum());
        }

        if (transactionSums.getBonusCreditSum() + e.getBonusCredit() < 0) {
            throw new PrinterTransactionBalanceException("Not enough bonus credit: " + transactionSums.getBonusCreditSum());
        }


        return super.create(e);
    }

    public Transaction createFromPaymentMapping(PaymentAbstract newPayment, Member payer, PaymentMapping paymentMapping) {

        Transaction newTransaction = new Transaction(
                newPayment.getCreatedBy(),
                "system payment mapping: " + newPayment.getCreatedComment(),
                payer,
                newPayment.getSum(),
                0
        );

        newTransaction.setPaymentMapping(paymentMapping);

        newTransaction = this.create(newTransaction);
        return newTransaction;
    }

    public List<Transaction> getByPaymentMappingNotDeleted(PaymentMapping paymentMapping) {
        return transactionRepository.findByPaymentMappingNotDeleted(paymentMapping);
    }
}
