package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.PaymentMappingPostDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentMappingTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.PaymentMappingRepository;
import cz.cvut.fit.kvasvojt.sinis.printer.business.TransactionService;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentMappingService extends AbstractDeleteService<PaymentMapping> {
    private final PaymentMappingRepository paymentMappingRepository;
    private final MembershipService membershipService;
    private final TransactionService transactionService;
    private final SemesterService semesterService;

    public PaymentMappingService(PaymentMappingRepository paymentMappingRepository, MembershipService membershipService, TransactionService transactionService, SemesterService semesterService) {
        this.paymentMappingRepository = paymentMappingRepository;
        this.membershipService = membershipService;
        this.transactionService = transactionService;
        this.semesterService = semesterService;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<PaymentMapping, Long> getRepository() {
        return this.paymentMappingRepository;
    }

    public PaymentMapping create(Member createdBy, PaymentMappingPostDto paymentMappingPostDto, Member member, PaymentAbstract payment, Semester semester) {

        Optional<PaymentMapping> paymentMappingOptional = paymentMappingRepository.findActiveMapping(payment);

        if (paymentMappingOptional.isPresent()) {
            delete(createdBy, "Delete because new mapping was created: " + paymentMappingPostDto.getCreatedComment(), paymentMappingOptional.get());
        }

        PaymentMapping paymentMapping = new PaymentMapping(createdBy, paymentMappingPostDto.getCreatedComment(), payment, false);

        if (paymentMappingPostDto.getType() == PaymentMappingTypeEnum.MEMBERSHIP) {
            for (MembershipTypeEnum membershipTypeEnum : paymentMappingPostDto.getMembershipType()) {
                //create
            }

            //  } else if (paymentMappingPostDto.getType() == PaymentMappingTypeEnum.PRINTER) {
        } else {

        }


        paymentMapping = this.create(paymentMapping);

        membershipService.createsFromPayment(member, paymentMapping, payment.getSum(), semester);

        return paymentMapping;
    }

    public void createFromPayment(PaymentAbstract newPayment, Member payer) {


        Optional<Semester> semesterOptional = semesterService.getCurrentSemesterForMapping();

        if (semesterOptional.isEmpty()) {
            System.out.println("Semester not found.");
            return;
        }


        PaymentMapping paymentMapping = new PaymentMapping(
                newPayment.getCreatedBy(),
                "system mapping: " + newPayment.getCreatedComment(),
                newPayment,
                true
        );

        paymentMapping = this.create(paymentMapping);

        System.out.println("  ");

        if (newPayment.isMappedToMembership()) {
            System.out.println(" isMappedToMembership ");
            List<Membership> membershipList = membershipService.createsFromPayment(payer, paymentMapping, newPayment.getSum(), semesterOptional.get());
            if (membershipList.isEmpty()) {
                this.delete(paymentMapping);
            }

        } else if (newPayment.isMappedToPrinter()) {
            System.out.println(" isMappedToPrinter ");
            transactionService.createFromPayment(newPayment, payer, paymentMapping);
        } else {
            this.delete(paymentMapping);
        }
    }

    public List<PaymentMapping> getByPaymentNotDeleted(PaymentAbstract payment) {
        return paymentMappingRepository.findByPaymentNotDeleted(payment);
    }


    @Override
    public PaymentMapping delete(Member login, String comment, PaymentMapping paymentMapping) {

        for (Transaction transaction : transactionService.getByPaymentMappingNotDeleted(paymentMapping)) {
            transactionService.delete(login, "Cascade delete from paymentMapping: " + comment, transaction);
        }
        return super.delete(login, comment, paymentMapping);
    }


    public Iterable<PaymentMapping> getByMemberId(Long memberId, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return paymentMappingRepository.findByMemberIdAndDeletedAtIsNull(memberId);
        } else {
            return paymentMappingRepository.findByMemberId(memberId);
        }
    }
}
