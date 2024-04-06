package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public abstract class PaymentAbstractService<T extends PaymentAbstract> extends AbstractDeleteService<T> {

    private static final Logger logger = LoggerFactory.getLogger(PaymentAbstractService.class);
    protected final PaymentMappingService paymentMappingService;
    protected final MemberService memberService;


    public PaymentAbstractService(PaymentMappingService paymentMappingService, MemberService memberService) {
        this.paymentMappingService = paymentMappingService;
        this.memberService = memberService;
    }

    @Override
    protected abstract RecordableDeleteEntityJpaRepository<T, Long> getRepository();


    @Transactional
    public T createWithMapping(T newPayment, Member loginMember) {
        newPayment.setCreatedBy(loginMember);
        newPayment = this.create(newPayment);


        try {
            Member payer = memberService.getValidEntityById(newPayment.getPayerId());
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
