package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.PaymentRepository;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class PaymentService extends PaymentAbstractService<PaymentAbstract> {
    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentMappingService paymentMappingService, MemberService memberService, PaymentRepository paymentRepository, Logger logger) {
        super(paymentMappingService, memberService, logger);
        this.paymentRepository = paymentRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<PaymentAbstract, Long> getRepository() {
        return this.paymentRepository;
    }

}
