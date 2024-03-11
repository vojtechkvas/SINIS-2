package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public abstract class PaymentAbstractService<T extends PaymentAbstract> extends AbstractDeleteService<T> {

    protected final PaymentMappingService paymentMappingService;
    protected final MemberService memberService;
    protected final Logger logger;


    public PaymentAbstractService(PaymentMappingService paymentMappingService, MemberService memberService, Logger logger) {
        this.paymentMappingService = paymentMappingService;
        this.memberService = memberService;
        this.logger = logger;
    }

    @Override
    protected abstract MyInterfaceDeleteJpaRepository<T, Long> getRepository();


    @Transactional
    public T createWithMapping(T newPayment, Member loginMember) {
        newPayment.setCreatedBy(loginMember);
        newPayment = this.create(newPayment);


        try {
            Member payer = memberService.getEntityById(newPayment.getPayerId());
            paymentMappingService.createFromPayment(newPayment, payer);
        } catch (NumberFormatException | EntityNotFoundException e) {
            logger.info("Payment with id = " + newPayment.getId() + " is not mapped, because it cannot be mapped to user.");
        }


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
