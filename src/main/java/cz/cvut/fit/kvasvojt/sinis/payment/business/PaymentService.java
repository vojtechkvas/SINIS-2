package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MembershipService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Payment;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.PaymentRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PaymentService  extends PaymentAbstractService<Payment> {
    private final PaymentRepository paymentRepository;


    public PaymentService(PaymentMappingService paymentMappingService, MembershipService membershipService, PaymentRepository paymentRepository) {
        super(paymentMappingService, membershipService);
        this.paymentRepository = paymentRepository;
    }

    @Override
    protected JpaRepository<Payment, Long> getRepository() {
        return this.paymentRepository;
    }

    @Override
    protected Optional<Member> findPayer(Payment bankTransfer) {
        return Optional.empty();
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

    public Iterable<Payment> readAll(Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return paymentRepository.findDeleted();
        } else {
            return paymentRepository.findNotDeleted();
        }
    }
}
