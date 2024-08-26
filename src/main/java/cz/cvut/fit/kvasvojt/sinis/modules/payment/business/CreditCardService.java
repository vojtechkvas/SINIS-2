package cz.cvut.fit.kvasvojt.sinis.modules.payment.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.CreditCard;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.repository.CreditCardRepository;
import org.springframework.stereotype.Service;

@Service
public class CreditCardService extends PaymentAbstractService<CreditCard> {
    private final CreditCardRepository creditCardRepository;


    public CreditCardService(PaymentMappingService paymentMappingService, CreditCardRepository creditCardRepository, MemberService memberService) {
        super(paymentMappingService, memberService);
        this.creditCardRepository = creditCardRepository;
    }


    @Override
    protected RecordableDeleteEntityJpaRepository<CreditCard, Long> getRepository() {
        return this.creditCardRepository;
    }

    @Override
    public CreditCard create(CreditCard creditCard) {

        if (creditCardRepository.existsByMerchantIdAndDeletedAtIsNull(creditCard.getMerchantId())) {
            throw new EntityAlreadyAssignedException("Cannot create credit card because payment with merchantId already exist.");
        }
        if (creditCardRepository.existsByOrderIdAndDeletedAtIsNull(creditCard.getOrderId())) {
            throw new EntityAlreadyAssignedException("Cannot create credit card because payment with orderId already exist.");
        }

        return super.create(creditCard);
    }

    @Override
    public CreditCard update(CreditCard creditCard) {

        if (creditCardRepository.existsByMerchantIdAndIdPaymentNot(creditCard.getMerchantId(), creditCard.getIdPayment())) {
            throw new EntityAlreadyAssignedException("Cannot create credit card because payment with merchantId already exist.");
        }

        if (creditCardRepository.existsByOrderIdAndIdPaymentNot(creditCard.getOrderId(), creditCard.getIdPayment())) {
            throw new EntityAlreadyAssignedException("Cannot create credit card because payment with orderId already exist.");
        }

        return super.update(creditCard);
    }
}
