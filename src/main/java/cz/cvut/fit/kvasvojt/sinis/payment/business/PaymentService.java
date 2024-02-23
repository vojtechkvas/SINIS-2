package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Payment;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.PaymentRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService extends PaymentAbstractService<Payment> {
    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentMappingService paymentMappingService, MemberService memberService, PaymentRepository paymentRepository) {
        super(paymentMappingService, memberService);
        this.paymentRepository = paymentRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<Payment, Long> getRepository() {
        return this.paymentRepository;
    }

    public Iterable<Payment> readAll(Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return paymentRepository.findDeleted();
        } else {
            return paymentRepository.findNotDeleted();
        }
    }
}
