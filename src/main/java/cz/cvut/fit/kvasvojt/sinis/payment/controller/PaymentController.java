package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.PaymentService;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.PaymentGetDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Payment;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PaymentController extends AbstractDeleteController<Payment, PaymentGetDto, PaymentGetDto> {

    private final PaymentService paymentService;

    PaymentController(ModelMapper modelMapper, PaymentService paymentService) {
        super(modelMapper);
        this.paymentService = paymentService;
    }

    @GetMapping("/payments")
    List<PaymentGetDto> getAll(@RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(paymentService.readAll(isDeletionRequested));
    }


    @Override
    @PatchMapping("/payments/{paymentId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long paymentId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, paymentId, loginMember);
    }

    @Override
    protected AbstractDeleteService<Payment> getService() {
        return paymentService;
    }


    @Override
    protected Class<Payment> getEntityClass() {
        return Payment.class;
    }

    @Override
    protected Class<PaymentGetDto> getDtoClass() {
        return PaymentGetDto.class;
    }
}
