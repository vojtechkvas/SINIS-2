package cz.cvut.fit.kvasvojt.sinis.modules.payment.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentMapping;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public abstract class PaymentAbstractService<T extends PaymentAbstract> extends AbstractDeleteService<T> {

    private static final Logger logger = LoggerFactory.getLogger(PaymentAbstractService.class);
    protected final PaymentMappingService paymentMappingService;
    protected final MemberService memberService;


    protected PaymentAbstractService(PaymentMappingService paymentMappingService, MemberService memberService) {
        this.paymentMappingService = paymentMappingService;
        this.memberService = memberService;
    }

    @Override
    protected abstract RecordableDeleteEntityJpaRepository<T, Long> getRepository();

    public void mappedPayment(T newPayment) {

        Member payer;
        try {
            payer = memberService.getValidEntityById(newPayment.getPayerId());
        } catch (NumberFormatException | EntityNotFoundException e) {
            logger.info("Payment11 with id = {} is not mapped, because it cannot be mapped to user.", newPayment.getId());
            return;
        }

        if (!newPayment.isReadyToBeMapped()) {
            logger.info("Payment with id = {} is not ready to be mapped.", newPayment.getId());
            return;

        }
        paymentMappingService.createFromPayment(newPayment, payer);

    }


    @Override
    public T delete(Member login, String comment, T entity) {

        for (PaymentMapping paymentMapping : paymentMappingService.getByPaymentNotDeleted(entity)) {
            paymentMappingService.delete(login, "Cascade delete from payment: " + comment, paymentMapping);
        }

        return super.delete(login, comment, entity);
    }
}
