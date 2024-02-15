package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.*;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.MemberAlreadyHasValidMembership;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.MembershipTypeService;
import cz.cvut.fit.kvasvojt.sinis.payment.business.PaymentMembershipForgivenessService;
import cz.cvut.fit.kvasvojt.sinis.payment.business.SemesterService;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.PaymentMembershipForgivenessGetDto;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.PaymentMembershipForgivenessPostDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMembershipForgiveness;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Semester;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@Validated
public class PaymentMembershipForgivenessController extends AbstractDeleteController<PaymentMembershipForgiveness, PaymentMembershipForgivenessGetDto, PaymentMembershipForgivenessPostDto> {


    private final MembershipTypeService membershipTypeService;
    private final PaymentMembershipForgivenessService paymentMembershipForgivenessService;
    private final MemberService memberService;
    private final SemesterService semesterService;

    PaymentMembershipForgivenessController(PaymentMembershipForgivenessService paymentMembershipForgivenessService, ModelMapper modelMapper, MembershipTypeService membershipTypeService, MemberService memberService, SemesterService semesterService) {
        super(modelMapper);
        this.paymentMembershipForgivenessService = paymentMembershipForgivenessService;
        this.membershipTypeService = membershipTypeService;
        this.memberService = memberService;
        this.semesterService = semesterService;
    }

    @GetMapping("/members/{memberId}/payment-membership-forgivenesses")
    List<PaymentMembershipForgivenessGetDto> getAll(@PathVariable Long memberId) {
        return convertManyToDTO(paymentMembershipForgivenessService.readByMembership_Member_Id(memberId));
    }

    @Transactional
    @PostMapping("/members/{memberId}/semesters/{semesterId}/payment-membership-forgivenesses")
    public ResponseEntity<?> create(@RequestBody PaymentMembershipForgivenessPostDto paymentMembershipWaivedPostDto, @PathVariable Long memberId, @PathVariable Long semesterId, @AuthenticationPrincipal Member loginMember) {

        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }

        Optional<Semester> semesterOptional = this.semesterService.getById(semesterId);

        if (semesterOptional.isEmpty()) {
            return new ResponseEntity<>("Semester not found with ID: " + semesterId, HttpStatus.NOT_FOUND);
        }

        Optional<MembershipType> membershipTypeOptional = this.membershipTypeService.readByMembershipType(paymentMembershipWaivedPostDto.getMembershipType());

        if (membershipTypeOptional.isEmpty()) {
            return new ResponseEntity<>("MembershipType not found: " + paymentMembershipWaivedPostDto.getMembershipType(), HttpStatus.NOT_FOUND);
        }

        PaymentMembershipForgiveness paymentMembershipWaived;
        try {
            paymentMembershipWaived = paymentMembershipForgivenessService.create(loginMember, paymentMembershipWaivedPostDto.getCreatedComment(), memberOptional.get(), membershipTypeOptional.get(), semesterOptional.get());
        } catch (MemberAlreadyHasValidMembership e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }


        return new ResponseEntity<>(convertToDto(paymentMembershipWaived), HttpStatus.CREATED);

    }

    @Override

    @PatchMapping("/payment-membership-forgivenesses/{paymentMembershipForgivenessId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long paymentMembershipForgivenessId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, paymentMembershipForgivenessId, loginMember);
    }

    @Override
    protected AbstractDeleteService<PaymentMembershipForgiveness> getService() {
        return this.paymentMembershipForgivenessService;
    }


    @Override
    protected Class<PaymentMembershipForgiveness> getEntityClass() {
        return PaymentMembershipForgiveness.class;
    }

    @Override
    protected Class<PaymentMembershipForgivenessGetDto> getDtoClass() {
        return PaymentMembershipForgivenessGetDto.class;
    }
}
