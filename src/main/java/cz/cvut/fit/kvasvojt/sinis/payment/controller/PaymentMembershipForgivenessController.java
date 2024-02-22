package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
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

        Member member = this.memberService.getEntityById(memberId);

        Semester semester = this.semesterService.getEntityById(semesterId);

        MembershipType membershipType = this.membershipTypeService.getByMembershipType(paymentMembershipWaivedPostDto.getMembershipType());


        PaymentMembershipForgiveness paymentMembershipWaived;

        paymentMembershipWaived = paymentMembershipForgivenessService.create(loginMember, paymentMembershipWaivedPostDto.getCreatedComment(), member, membershipType, semester);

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
