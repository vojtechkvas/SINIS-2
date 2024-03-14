package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.PaymentMappingService;
import cz.cvut.fit.kvasvojt.sinis.payment.business.PaymentService;
import cz.cvut.fit.kvasvojt.sinis.payment.business.SemesterService;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.PaymentMappingResponseDto;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.PaymentMappingCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Semester;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class PaymentMappingController extends AbstractDeleteController<PaymentMapping, PaymentMappingResponseDto, PaymentMappingResponseDto> {


    private final PaymentMappingService paymentMappingService;
    private final MemberService memberService;
    private final SemesterService semesterService;
    private final PaymentService paymentService;


    PaymentMappingController(PaymentMappingService paymentMappingService, ModelMapper modelMapper, MemberService memberService, SemesterService semesterService, PaymentService paymentService) {
        super(modelMapper);
        this.paymentMappingService = paymentMappingService;
        this.memberService = memberService;
        this.semesterService = semesterService;
        this.paymentService = paymentService;
    }

    @Override
    @GetMapping("/payment-mappings")
    public Iterable<PaymentMappingResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @GetMapping("/members/{memberId}/payment-mappings")
    Iterable<PaymentMappingResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(paymentMappingService.getByMemberId(memberId, isDeletionRequested));
    }

    @PostMapping("/members/{memberId}/semesters/{semesterId}/payments/{paymentId}/payment-mappings")
    public ResponseEntity<?> create(@Validated @RequestBody PaymentMappingCreateDto paymentMappingCreateDto, @PathVariable Long memberId, @PathVariable Long semesterId, @PathVariable Long paymentId, @AuthenticationPrincipal Member loginMember) {
        Member member = this.memberService.getEntityById(memberId);
        Semester semester = this.semesterService.getEntityById(semesterId);
        PaymentAbstract payment = this.paymentService.getEntityById(paymentId);

        PaymentMapping newAPaymentMapping = paymentMappingService.create(loginMember, paymentMappingCreateDto, member, payment, semester);

        return new ResponseEntity<>(convertToDto(newAPaymentMapping), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/payment-mappings/{paymentMappingId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long paymentMappingId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, paymentMappingId, loginMember);
    }

    @Override
    protected AbstractDeletedService<PaymentMapping> getService() {
        return paymentMappingService;
    }


    @Override
    protected Class<PaymentMapping> getEntityClass() {
        return PaymentMapping.class;
    }

    @Override
    protected Class<PaymentMappingResponseDto> getDtoClass() {
        return PaymentMappingResponseDto.class;
    }


}
