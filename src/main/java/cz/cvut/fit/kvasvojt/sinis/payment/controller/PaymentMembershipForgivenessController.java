package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.PaymentMembershipForgivenessService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMembershipForgiveness;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.PaymentMembershipForgivenessCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.PaymentMembershipForgivenessResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
public class PaymentMembershipForgivenessController extends AbstractDeleteController<PaymentMembershipForgiveness, PaymentMembershipForgivenessResponseDto, PaymentMembershipForgivenessCreateDto> {


    private final PaymentMembershipForgivenessService paymentMembershipForgivenessService;


    PaymentMembershipForgivenessController(PaymentMembershipForgivenessService paymentMembershipForgivenessService, ModelMapper modelMapper) {
        super(modelMapper);
        this.paymentMembershipForgivenessService = paymentMembershipForgivenessService;
    }

    @GetMapping("/members/{idMember}/payment-membership-forgivenesses")
    Iterable<PaymentMembershipForgivenessResponseDto> getAll(@PathVariable Long idMember) {
        return convertManyToDTO(paymentMembershipForgivenessService.getByMembership_Member_Id(idMember));
    }

    @Transactional
    @PostMapping("/payment-membership-forgivenesses")
    @PreAuthorize("@paymentAuthorization.isAccountant(authentication)")
    public ResponseEntity<?> create(@RequestBody PaymentMembershipForgivenessCreateDto paymentMembershipWaivedCreateDto, @AuthenticationPrincipal Member loginMember) {

        PaymentMembershipForgiveness paymentMembershipWaived = paymentMembershipForgivenessService.create(paymentMembershipWaivedCreateDto, loginMember);

        return new ResponseEntity<>(convertToDto(paymentMembershipWaived), HttpStatus.CREATED);
    }

    @Override
    @PatchMapping("/payment-membership-forgivenesses/{idPaymentMembershipForgiveness}")
    @PreAuthorize("@paymentAuthorization.isAccountant(authentication)")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long idPaymentMembershipForgiveness, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, idPaymentMembershipForgiveness, loginMember);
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
