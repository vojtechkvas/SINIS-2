package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.*;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.*;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;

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


        PaymentMembershipForgiveness paymentMembershipWaived = paymentMembershipForgivenessService.create(loginMember, paymentMembershipWaivedPostDto.getCreatedComment(), memberOptional.get(), membershipTypeOptional.get(), semesterOptional.get());

        return new ResponseEntity<>(convertToDto(paymentMembershipWaived), HttpStatus.CREATED);

    }

    @Override
    @PatchMapping("/payment-membership-forgivenesses/{paymentMembershipForgivenessesId}")
    public ResponseEntity<?> create(DeletedPostDto deletedPostDto, Long paymentMembershipForgivenessesId, Member loginMember) {
        return createImp(deletedPostDto, paymentMembershipForgivenessesId, loginMember);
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
