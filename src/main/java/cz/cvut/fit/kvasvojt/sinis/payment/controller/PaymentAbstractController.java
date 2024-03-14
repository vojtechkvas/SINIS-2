package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.PaymentService;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.PaymentResponseDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentAbstract;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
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
    public Iterable<PaymentResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @Override
    @PatchMapping("/payments/{paymentId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long paymentId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, paymentId, loginMember);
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
