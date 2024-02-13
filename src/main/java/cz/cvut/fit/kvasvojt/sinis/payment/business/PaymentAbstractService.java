package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MembershipService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Payment;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public abstract class PaymentAbstractService<T extends Payment> extends AbstractDeleteService<T> {


    private final PaymentMappingService paymentMappingService;
    private final MembershipService membershipService;


    public PaymentAbstractService(PaymentMappingService paymentMappingService, MembershipService membershipService) {

        this.paymentMappingService = paymentMappingService;
        this.membershipService = membershipService;
    }

    @Override
    protected abstract JpaRepository<T, Long> getRepository();


    @Transactional
    public T createWithMapping(T newPayment, Member loginMember) {
        newPayment.setCreatedBy(loginMember);
        newPayment = this.create(newPayment);

        Optional<Member> payerOptional = findPayer(newPayment);

        if (payerOptional.isEmpty()) {
            System.out.println("Payment not link to user.");
            return newPayment;
        }

        PaymentMapping paymentMapping = new PaymentMapping(
                loginMember,
                "automatic mapping",
                newPayment,
                true
        );

        paymentMappingService.create(paymentMapping);
        membershipService.creates(payerOptional.get(), paymentMapping, newPayment.getSum());

        return newPayment;
    }


    protected abstract Optional<Member> findPayer(T bankTransfer);
}
