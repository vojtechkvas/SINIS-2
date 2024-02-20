package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Payment;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public abstract class PaymentAbstractService<T extends Payment> extends AbstractDeleteService<T> {

    protected final PaymentMappingService paymentMappingService;
    protected final MemberService memberService;


    public PaymentAbstractService(PaymentMappingService paymentMappingService, MemberService memberService) {
        this.paymentMappingService = paymentMappingService;
        this.memberService = memberService;
    }

    @Override
    protected abstract JpaRepository<T, Long> getRepository();


    @Transactional
    public T createWithMapping(T newPayment, Member loginMember) {
        newPayment.setCreatedBy(loginMember);
        newPayment = this.create(newPayment);

        Optional<Member> payerOptional = Optional.empty();
        try {
            payerOptional = memberService.getById(newPayment.getPayerId());
        } catch (NumberFormatException e) {
            System.out.println("newPayment.getPayerId() cannot be converted to Long.");
        }

        if (payerOptional.isEmpty()) {
            System.out.println("Payment not link to user.");
            return newPayment;
        }

        paymentMappingService.createFromPayment(newPayment, payerOptional.get());

        return newPayment;
    }


    @Override
    public T delete(Member login, String comment, T entity) {


        for (PaymentMapping paymentMapping : paymentMappingService.getByPaymentNotDeleted(entity)) {
            paymentMappingService.delete(login, "Cascade delete from payment: " + comment, paymentMapping);
        }


        return super.delete(login, comment, entity);
    }
}
