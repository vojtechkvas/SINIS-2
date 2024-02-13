package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MembershipService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Payment;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.PaymentMappingRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentMappingService extends AbstractDeleteService<PaymentMapping> {
    private final PaymentMappingRepository paymentMappingRepository;
    private final MembershipService membershipService;

    public PaymentMappingService(PaymentMappingRepository paymentMappingRepository, MembershipService membershipService) {
        this.paymentMappingRepository = paymentMappingRepository;
        this.membershipService = membershipService;
    }

    @Override
    protected JpaRepository<PaymentMapping, Long> getRepository() {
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

        membershipService.creates(member, paymentMapping, payment.getSum());

        return paymentMapping;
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



    /*
        public T create(T e) {
        if (e.getId() != null && getRepository().existsById(e.getId())) {
            throw new IllegalArgumentException("Cannot create already created entity.");
        }
        try {
            e = getRepository().save(e);
        } catch (DataIntegrityViolationException e2) {
            throw new IllegalArgumentException(e2.getMessage());
        }
        return e;
    }

     */
}
