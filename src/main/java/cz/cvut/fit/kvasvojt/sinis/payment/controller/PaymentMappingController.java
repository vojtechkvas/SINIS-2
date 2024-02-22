package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.PaymentMappingService;
import cz.cvut.fit.kvasvojt.sinis.payment.business.PaymentService;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.PaymentMappingGetDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Payment;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PaymentMappingController extends AbstractDeleteController<PaymentMapping, PaymentMappingGetDto, PaymentMappingGetDto> {


    private final PaymentMappingService paymentMappingService;
    private final MemberService memberService;
    private final PaymentService paymentService;

    PaymentMappingController(PaymentMappingService paymentMappingService, ModelMapper modelMapper, MemberService memberService, PaymentService paymentService) {
        super(modelMapper);
        this.paymentMappingService = paymentMappingService;
        this.memberService = memberService;
        this.paymentService = paymentService;
    }


    @GetMapping("/payment-mappings")
    List<PaymentMappingGetDto> getAllByMemberId(@RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(paymentMappingService.readAll(isDeletionRequested));
    }
/*
    @GetMapping("/members/{memberId}/payment-mappings")
    List<PaymentMappingGetDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(paymentMappingService.readByMemberId(memberId, isDeletionRequested));
    }
*/

    @PostMapping("/members/{memberId}/payments/{paymentId}/payment-mappings")
    public ResponseEntity<?> create(@Validated @RequestBody CreatedPostDto createdPostDto, @PathVariable Long memberId, @PathVariable Long paymentId, @AuthenticationPrincipal Member loginMember) {
        Member member = this.memberService.getEntityById(memberId);

        Payment payment = this.paymentService.getEntityById(paymentId);

        PaymentMapping newAPaymentMapping = paymentMappingService.create(loginMember, createdPostDto.getCreatedComment(), member, payment);

        return new ResponseEntity<>(convertToDto(newAPaymentMapping), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/payment-mappings/{paymentMappingId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long paymentMappingId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, paymentMappingId, loginMember);
    }

    @Override
    protected AbstractDeleteService<PaymentMapping> getService() {
        return paymentMappingService;
    }


    @Override
    protected Class<PaymentMapping> getEntityClass() {
        return PaymentMapping.class;
    }

    @Override
    protected Class<PaymentMappingGetDto> getDtoClass() {
        return PaymentMappingGetDto.class;
    }


}
