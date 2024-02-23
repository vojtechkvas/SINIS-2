package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Payment;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import jakarta.persistence.EntityNotFoundException;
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
    protected abstract MyInterfaceDeleteJpaRepository<T, Long> getRepository();


    @Transactional
    public T createWithMapping(T newPayment, Member loginMember) {
        newPayment.setCreatedBy(loginMember);
        newPayment = this.create(newPayment);

        Member payer = null;
        try {
            payer = memberService.getEntityById(newPayment.getPayerId());
        } catch (NumberFormatException | EntityNotFoundException e) {
            System.out.println("newPayment.getPayerId() cannot be converted to Long.");
        }


        paymentMappingService.createFromPayment(newPayment, payer);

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
