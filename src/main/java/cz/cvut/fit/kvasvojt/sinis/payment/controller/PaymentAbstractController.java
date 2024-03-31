package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.business.PaymentService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.PaymentResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class PaymentAbstractController extends AbstractDeleteController<PaymentAbstract, PaymentResponseDto, PaymentResponseDto> {

    private final PaymentService paymentService;

    PaymentAbstractController(ModelMapper modelMapper, PaymentService paymentService) {
        super(modelMapper);
        this.paymentService = paymentService;
    }

    @Override
    @GetMapping("/payments")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public Iterable<PaymentResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @Override
    @PatchMapping("/payments/{idPayment}")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long idPayment, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, idPayment, loginMember);
    }

    @Override
    protected AbstractDeletedService<PaymentAbstract> getService() {
        return paymentService;
    }


    @Override
    protected Class<PaymentAbstract> getEntityClass() {
        return PaymentAbstract.class;
    }

    @Override
    protected Class<PaymentResponseDto> getDtoClass() {
        return PaymentResponseDto.class;
    }
}
