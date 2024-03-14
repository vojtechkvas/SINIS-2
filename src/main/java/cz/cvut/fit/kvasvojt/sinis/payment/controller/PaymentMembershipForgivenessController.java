package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.MembershipTypeService;
import cz.cvut.fit.kvasvojt.sinis.payment.business.PaymentMembershipForgivenessService;
import cz.cvut.fit.kvasvojt.sinis.payment.business.SemesterService;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.PaymentMembershipForgivenessResponseDto;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.PaymentMembershipForgivenessCreateDto;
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

@RestController
@Validated
public class PaymentMembershipForgivenessController extends AbstractDeleteController<PaymentMembershipForgiveness, PaymentMembershipForgivenessResponseDto, PaymentMembershipForgivenessCreateDto> {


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
    Iterable<PaymentMembershipForgivenessResponseDto> getAll(@PathVariable Long memberId) {
        return convertManyToDTO(paymentMembershipForgivenessService.getByMembership_Member_Id(memberId));
    }

    @Transactional
    @PostMapping("/members/{memberId}/semesters/{semesterId}/payment-membership-forgivenesses")
    public ResponseEntity<?> create(@RequestBody PaymentMembershipForgivenessCreateDto paymentMembershipWaivedCreateDto, @PathVariable Long memberId, @PathVariable Long semesterId, @AuthenticationPrincipal Member loginMember) {

        Member member = this.memberService.getEntityById(memberId);
        Semester semester = this.semesterService.getEntityById(semesterId);
        MembershipType membershipType = this.membershipTypeService.getByMembershipType(paymentMembershipWaivedCreateDto.getMembershipType());

        PaymentMembershipForgiveness paymentMembershipWaived = paymentMembershipForgivenessService.create(loginMember, paymentMembershipWaivedCreateDto.getCreatedComment(), member, membershipType, semester);

        return new ResponseEntity<>(convertToDto(paymentMembershipWaived), HttpStatus.CREATED);
    }

    @Override
    @PatchMapping("/payment-membership-forgivenesses/{paymentMembershipForgivenessId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long paymentMembershipForgivenessId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, paymentMembershipForgivenessId, loginMember);
    }

    @Override
    protected AbstractDeletedService<PaymentMembershipForgiveness> getService() {
        return this.paymentMembershipForgivenessService;
    }


    @Override
    protected Class<PaymentMembershipForgiveness> getEntityClass() {
        return PaymentMembershipForgiveness.class;
    }

    @Override
    protected Class<PaymentMembershipForgivenessResponseDto> getDtoClass() {
        return PaymentMembershipForgivenessResponseDto.class;
    }
}
