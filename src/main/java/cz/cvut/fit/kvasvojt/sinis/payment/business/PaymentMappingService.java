package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.PaymentMappingRepository;
import cz.cvut.fit.kvasvojt.sinis.printer.business.TransactionService;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentMappingService extends AbstractDeleteService<PaymentMapping> {
    private final PaymentMappingRepository paymentMappingRepository;
    private final MembershipService membershipService;
    private final TransactionService transactionService;

    public PaymentMappingService(PaymentMappingRepository paymentMappingRepository, MembershipService membershipService, TransactionService transactionService) {
        this.paymentMappingRepository = paymentMappingRepository;
        this.membershipService = membershipService;
        this.transactionService = transactionService;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<PaymentMapping, Long> getRepository() {
        return this.paymentMappingRepository;
    }

    public PaymentMapping create(Member createdBy, String createdComment, Member member, PaymentAbstract payment) {


        PaymentMapping paymentMapping = new PaymentMapping(createdBy, createdComment, payment, false);

        paymentMapping = super.create(paymentMapping);

        membershipService.createsFromPayment(member, paymentMapping, payment.getSum());

        return paymentMapping;
    }

    public PaymentMapping createFromPayment(PaymentAbstract newPayment, Member payer) {
        PaymentMapping paymentMapping = new PaymentMapping(
                newPayment.getCreatedBy(),
                "system mapping: " + newPayment.getCreatedComment(),
                newPayment,
                true
        );

        paymentMapping = this.create(paymentMapping);

        if (newPayment.isMappedToMembership()) {
            List<Membership> membershipList = membershipService.createsFromPayment(payer, paymentMapping, newPayment.getSum());
            if (membershipList.isEmpty()) {
                this.delete(paymentMapping);
            }

        } else if (newPayment.isMappedToPrinter()) {
            System.out.println(" isMappedToPrinter ");
            transactionService.createFromPayment(newPayment, payer, paymentMapping);
            return paymentMapping;
        } else {
            this.delete(paymentMapping);
        }
        return paymentMapping;
    }

    public List<PaymentMapping> getByPaymentNotDeleted(PaymentAbstract payment) {
        return paymentMappingRepository.findByPaymentNotDeleted(payment);
    }


    @Override
    public PaymentMapping delete(Member login, String comment, PaymentMapping paymentMapping) {

        for (Transaction transaction : transactionService.getByPaymentMappingNotDeleted(paymentMapping)) {
            transactionService.delete(login, "Cascade delete from paymentMapping: " + comment, transaction);
        }
        return super.delete(login, comment, paymentMapping);
    }


    public Iterable<PaymentMapping> getByMemberId(Long memberId, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return paymentMappingRepository.findByMemberIdAndDeletedAtIsNull(memberId);
        } else {
            return paymentMappingRepository.findByMemberId(memberId);
        }
    }
}
