package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.CreditCard;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.CreditCardRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class CreditCardService extends PaymentAbstractService<CreditCard> {
    private final CreditCardRepository creditCardRepository;


    public CreditCardService(PaymentMappingService paymentMappingService, CreditCardRepository creditCardRepository, MemberService memberService) {
        super(paymentMappingService, memberService);

        this.creditCardRepository = creditCardRepository;
    }


    @Override
    protected MyInterfaceDeleteJpaRepository<CreditCard, Long> getRepository() {
        return this.creditCardRepository;
    }


    public Iterable<CreditCard> readAll(Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return creditCardRepository.findDeleted();
        } else {
            return creditCardRepository.findNotDeleted();
        }
    }
}
