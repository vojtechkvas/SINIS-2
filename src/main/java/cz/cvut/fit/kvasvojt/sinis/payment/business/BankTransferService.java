package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MembershipService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.BankTransfer;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.BankTransferRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BankTransferService extends PaymentAbstractService<BankTransfer> {

    private final BankTransferRepository bankTransferRepository;
    private final MemberService memberService;


    public BankTransferService(PaymentMappingService paymentMappingService, MembershipService membershipService, BankTransferRepository bankTransferRepository, MemberService memberService) {
        super(paymentMappingService, membershipService);

        this.bankTransferRepository = bankTransferRepository;
        this.memberService = memberService;
    }

    @Override
    protected JpaRepository<BankTransfer, Long> getRepository() {
        return this.bankTransferRepository;
    }

    public Iterable<BankTransfer> readAll(Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return bankTransferRepository.findDeleted();
        } else {
            return bankTransferRepository.findNotDeleted();
        }
    }

    /*
    @Transactional
    public BankTransfer createWithMapping(BankTransfer newBankTransfer, Member loginMember) {
        newBankTransfer.setCreatedBy(loginMember);

        newBankTransfer = super.create(newBankTransfer);

        Optional<Member> payerOptional = findPayer(newBankTransfer);

        if (payerOptional.isEmpty()) {
            System.out.println("Payment not link to user.");
            return newBankTransfer;
        }

//
//        List<MembershipType> membershipTypeList = membershipTypeService.getMembershipTypesBySum(newBankTransfer.getSum());
//
//        if (membershipTypeList.isEmpty()) {
//            System.out.println("Membership type list not found.");
//            return newBankTransfer;
//        }


        PaymentMapping paymentMapping = new PaymentMapping(
                loginMember,
                "automatic mapping",
                newBankTransfer,
                true
        );

        paymentMappingService.create(paymentMapping);

        membershipService.creates(payerOptional.get(), paymentMapping, newBankTransfer.getSum());


        return newBankTransfer;
    }



    */

    protected Optional<Member> findPayer(BankTransfer bankTransfer) {
        try {
            Long memberId = Long.valueOf(bankTransfer.getVariable().trim());
            return memberService.getById(memberId);
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }
}
