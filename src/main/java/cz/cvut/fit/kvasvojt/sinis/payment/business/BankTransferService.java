package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.BankTransfer;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.BankTransferRepository;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class BankTransferService extends PaymentAbstractService<BankTransfer> {

    private final BankTransferRepository bankTransferRepository;


    public BankTransferService(PaymentMappingService paymentMappingService, BankTransferRepository bankTransferRepository, MemberService memberService, Logger logger) {
        super(paymentMappingService, memberService, logger );

        this.bankTransferRepository = bankTransferRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<BankTransfer, Long> getRepository() {
        return this.bankTransferRepository;
    }


    @Override
    public BankTransfer create(BankTransfer e) {
        if (bankTransferRepository.existsByBankTransactionIdAndDeletedAtIsNull(e.getBankTransactionId())) {
            throw new AttributeOfEntityTakenException("BankTransfer already exist with transaction id.");
        }

        return super.create(e);
    }
}
