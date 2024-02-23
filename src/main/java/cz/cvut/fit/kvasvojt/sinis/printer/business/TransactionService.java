package cz.cvut.fit.kvasvojt.sinis.printer.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Payment;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.printer.business.exception.PrinterTransactionBalanceException;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import cz.cvut.fit.kvasvojt.sinis.printer.repository.TransactionRepository;
import cz.cvut.fit.kvasvojt.sinis.printer.repository.TransactionSums;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService extends AbstractDeleteService<Transaction> {

    private final TransactionRepository transactionRepository;


    public TransactionService(TransactionRepository transactionRepository) {

        this.transactionRepository = transactionRepository;
    }


    public TransactionSums getBalanceOfMember(Member member) {
        return transactionRepository.findBalanceOfMember(member);
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<Transaction, Long> getRepository() {
        return this.transactionRepository;
    }

    public Iterable<Transaction> readAll(Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return transactionRepository.findDeleted();
        } else {
            return transactionRepository.findNotDeleted();
        }
    }

    public Iterable<Transaction> readByMemberId(Long memberId, Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return transactionRepository.findByMemberIdDeleted(memberId);
        } else {
            return transactionRepository.findByMemberIdNotDeleted(memberId);
        }
    }


    public Transaction create(Transaction e, Member member) {

        TransactionSums transactionSums = getBalanceOfMember(member);

        if (transactionSums.getCreditSum() + e.getCredit() < 0) {
            throw new PrinterTransactionBalanceException("Not enough credit: " + transactionSums.getCreditSum());
        }

        if (transactionSums.getBonusCreditSum() + e.getBonusCredit() < 0) {
            throw new PrinterTransactionBalanceException("Not enough bonus credit: " + transactionSums.getBonusCreditSum());
        }

        System.out.println(e.getBonusCredit());
        System.out.println(transactionSums.getBonusCreditSum() + e.getBonusCredit());
        System.out.println(transactionSums.getBonusCreditSum() + e.getBonusCredit() < 0);
        System.out.println(transactionSums.getBonusCreditSum());
        System.out.println(transactionSums.getBonusCreditSum());
        System.out.println(transactionSums.getCreditSum());

        return super.create(e);
    }

    public Transaction createFromPayment(Payment newPayment, Member payer, PaymentMapping paymentMapping) {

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
