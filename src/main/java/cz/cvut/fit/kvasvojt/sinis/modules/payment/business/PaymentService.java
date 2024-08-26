package cz.cvut.fit.kvasvojt.sinis.modules.payment.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService extends PaymentAbstractService<PaymentAbstract> {
    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentMappingService paymentMappingService, MemberService memberService, PaymentRepository paymentRepository) {
        super(paymentMappingService, memberService);
        this.paymentRepository = paymentRepository;
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<PaymentAbstract, Long> getRepository() {
        return this.paymentRepository;
    }

}
