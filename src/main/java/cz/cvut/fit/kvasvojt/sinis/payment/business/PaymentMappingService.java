package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Payment;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.PaymentMappingRepository;
import cz.cvut.fit.kvasvojt.sinis.printer.business.TransactionService;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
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

/*
    public Iterable<PaymentMapping> readByMemberId(Long memberId, Boolean isDeletionRequested) {
        if (isDeletionRequested){
            return paymentMappingRepository.findByMemberIdDeleted(memberId);
        }else {
            return paymentMappingRepository.findByMemberIdNotDeleted(memberId);
        }
    }
    */

    public Iterable<PaymentMapping> readAll(Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return paymentMappingRepository.findDeleted();
        } else {
            return paymentMappingRepository.findNotDeleted();
        }
    }

    public PaymentMapping create(Member createdBy, String createdComment, Member member, Payment payment) {


        PaymentMapping paymentMapping = new PaymentMapping(createdBy, createdComment, payment, false);

        paymentMapping = super.create(paymentMapping);

        membershipService.createsFromPayment(member, paymentMapping, payment.getSum());

        return paymentMapping;
    }

    public PaymentMapping createFromPayment(Payment newPayment, Member payer) {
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

    public  List<PaymentMapping>   getByPaymentNotDeleted(Payment payment) {

        return  paymentMappingRepository.findByPaymentNotDeleted(  payment);
    }

    /*
    @Override
    public PaymentMapping create(PaymentMapping e) {

        if (paymentMappingRepository.findDeleted()  ){
            throw new IllegalArgumentException("Cannot create already created entity.");

        }

        return     super.create( e );
    }
    */

    @Override
    public PaymentMapping delete(Member login, String comment, PaymentMapping paymentMapping) {

        for (Transaction transaction : transactionService.getByPaymentMappingNotDeleted(paymentMapping)) {
            transactionService.delete(login, "Cascade delete from paymentMapping: " + comment, transaction);
        }
        return super.delete(login, comment, paymentMapping);
    }
}
