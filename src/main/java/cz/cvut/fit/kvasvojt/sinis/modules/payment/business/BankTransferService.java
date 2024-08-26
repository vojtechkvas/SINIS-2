package cz.cvut.fit.kvasvojt.sinis.modules.payment.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.BankTransfer;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.repository.BankTransferRepository;
import org.springframework.stereotype.Service;

@Service
public class BankTransferService extends PaymentAbstractService<BankTransfer> {

    private final BankTransferRepository bankTransferRepository;


    public BankTransferService(PaymentMappingService paymentMappingService, BankTransferRepository bankTransferRepository, MemberService memberService) {
        super(paymentMappingService, memberService);

        this.bankTransferRepository = bankTransferRepository;
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<BankTransfer, Long> getRepository() {
        return this.bankTransferRepository;
    }


    @Override
    public BankTransfer create(BankTransfer e) {

        if (bankTransferRepository.existsByBankTransactionIdAndDeletedAtIsNull(e.getBankTransactionId())) {
            throw new AttributeOfEntityTakenException("BankTransfer already exist with this bank transaction id.");
        }

        return super.create(e);
    }
}
