package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.BankTransfer;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.BankTransferRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class BankTransferService extends PaymentAbstractService<BankTransfer> {

    private final BankTransferRepository bankTransferRepository;


    public BankTransferService(PaymentMappingService paymentMappingService, BankTransferRepository bankTransferRepository, MemberService memberService) {
        super(paymentMappingService, memberService);

        this.bankTransferRepository = bankTransferRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<BankTransfer, Long> getRepository() {
        return this.bankTransferRepository;
    }

    public Iterable<BankTransfer> readAll(Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return bankTransferRepository.findDeleted();
        } else {
            return bankTransferRepository.findNotDeleted();
        }
    }
}
