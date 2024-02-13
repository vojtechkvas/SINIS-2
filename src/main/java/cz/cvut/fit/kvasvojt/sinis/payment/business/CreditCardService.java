package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MembershipService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.CreditCard;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.CreditCardRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CreditCardService extends PaymentAbstractService<CreditCard> {
    private final CreditCardRepository creditCardRepository;

    public CreditCardService(PaymentMappingService paymentMappingService, MembershipService membershipService, CreditCardRepository creditCardRepository) {
        super(paymentMappingService, membershipService);

        this.creditCardRepository = creditCardRepository;
    }



    @Override
    protected JpaRepository<CreditCard, Long> getRepository() {
        return this.creditCardRepository;
    }

    @Override
    protected Optional<Member> findPayer(CreditCard bankTransfer) {
        return Optional.empty();
    }


    public Iterable<CreditCard> readAll(Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return creditCardRepository.findDeleted();
        } else {
            return creditCardRepository.findNotDeleted();
        }
    }
}
