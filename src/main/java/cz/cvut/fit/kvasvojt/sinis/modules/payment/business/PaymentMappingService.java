package cz.cvut.fit.kvasvojt.sinis.modules.payment.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.exception.PaymentMappingException;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.*;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.PaymentMappingTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.PaymentMappingCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.repository.PaymentMappingRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.business.TransactionService;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Transaction;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentMappingService extends AbstractDeleteService<PaymentMapping> {
    private static final Logger logger = LoggerFactory.getLogger(PaymentMappingService.class);
    private final PaymentMappingRepository paymentMappingRepository;
    private final MembershipService membershipService;
    private final TransactionService transactionService;
    private final SemesterService semesterService;
    private final MembershipTypeService membershipTypeService;
    private final MemberService memberService;


    public PaymentMappingService(PaymentMappingRepository paymentMappingRepository, MembershipService membershipService, TransactionService transactionService, SemesterService semesterService, MembershipTypeService membershipTypeService, MemberService memberService) {
        this.paymentMappingRepository = paymentMappingRepository;
        this.membershipService = membershipService;
        this.transactionService = transactionService;
        this.semesterService = semesterService;
        this.membershipTypeService = membershipTypeService;

        this.memberService = memberService;
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<PaymentMapping, Long> getRepository() {
        return this.paymentMappingRepository;
    }

    @Transactional
    public PaymentMapping create(Member createdBy, PaymentMappingCreateDto paymentMappingCreateDto, PaymentAbstract payment) {

        Member member = this.memberService.getValidEntityById(paymentMappingCreateDto.getIdMember());
        Semester semester = this.semesterService.getEntityById(paymentMappingCreateDto.getIdSemester());

        if (payment.isDeleted()) {
            throw new PaymentMappingException("Unable to map deleted payment");
        }

        Optional<PaymentMapping> paymentMappingOptional = paymentMappingRepository.findActiveMapping(payment);

        if (paymentMappingOptional.isPresent()) {
            delete(createdBy, "Delete because new mapping was created: " + paymentMappingCreateDto.getCreatedComment(), paymentMappingOptional.get());
        }

        PaymentMapping paymentMapping = new PaymentMapping(createdBy, paymentMappingCreateDto.getCreatedComment(), payment, false);
        paymentMapping = this.create(paymentMapping);

        if (paymentMappingCreateDto.getMappedTo() == PaymentMappingTypeEnum.MEMBERSHIP) {
            for (MembershipTypeEnum membershipTypeEnum : paymentMappingCreateDto.getMembershipTypeList()) {
                MembershipType membershipType = membershipTypeService.getByMembershipType(membershipTypeEnum);
                Membership membership = new Membership(member, membershipType, semester);

                membership.setPaymentMapping(paymentMapping);

                membershipService.create(membership);
            }
        } else if (paymentMappingCreateDto.getMappedTo() == PaymentMappingTypeEnum.PRINTER) {
            transactionService.createFromPaymentMapping(payment, member, paymentMapping);
        }

        return paymentMapping;
    }

    public void createFromPayment(PaymentAbstract newPayment, Member payer) {


        Optional<Semester> semesterOptional = semesterService.getCurrentSemesterForMapping();
        if (semesterOptional.isEmpty()) {
            logger.info("Payment with id = " + newPayment.getId() + " is not mapped, because semester for mapping not found.");
            return;
        }


        PaymentMapping paymentMapping = new PaymentMapping(
                newPayment.getCreatedBy(),
                "system mapping: " + newPayment.getCreatedComment(),
                newPayment,
                true
        );

        paymentMapping = this.create(paymentMapping);


        if (newPayment.isMappedToMembership()) {
            List<Membership> membershipList = membershipService.createsFromPaymentMapping(payer, paymentMapping, newPayment.getSum(), semesterOptional.get());
            if (membershipList.isEmpty()) {
                logger.info("Payment with id = " + newPayment.getId() + " is not mapped, because unable to make decision if map to which membership, maybe already member owns membership.");
                this.delete(paymentMapping);
            }

        } else if (newPayment.isMappedToPrinter()) {
            transactionService.createFromPaymentMapping(newPayment, payer, paymentMapping);
        } else {
            logger.info("Payment with id = " + newPayment.getId() + " is not mapped, because unable to make decision if map to printer or membership.");

            this.delete(paymentMapping);
        }
    }

    public Iterable<PaymentMapping> getByPaymentNotDeleted(PaymentAbstract payment) {
        return paymentMappingRepository.findByPaymentAndDeletedAtIsNull(payment);
    }


    @Override
    public PaymentMapping delete(Member login, String comment, PaymentMapping paymentMapping) {

        logger.info("PaymentMapping with id = " + paymentMapping.getIdPaymentMapping() + " delete.");
        for (Transaction transaction : transactionService.getByPaymentMappingNotDeleted(paymentMapping)) {
            transactionService.delete(login, "Cascade delete from paymentMapping: " + comment, transaction);
        }
        return super.delete(login, comment, paymentMapping);
    }


    public Iterable<PaymentMapping> getByMemberId(Long idMember, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return paymentMappingRepository.findByMemberIdAndDeletedAtIsNull(idMember);
        } else {
            return paymentMappingRepository.findByMemberId(idMember);
        }
    }
}
