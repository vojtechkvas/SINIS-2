package cz.cvut.fit.kvasvojt.sinis.modules.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.PaymentService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.PaymentResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "Payment")
@RestController
public class PaymentAbstractController extends AbstractDeleteController<PaymentAbstract, PaymentResponseDto, PaymentResponseDto> {

    private final PaymentService paymentService;

    PaymentAbstractController(ModelMapper modelMapper, PaymentService paymentService) {
        super(modelMapper);
        this.paymentService = paymentService;
    }

    @Operation(
            summary = "Get all payments",
            description = "This endpoint return payments. Endpoint can filter out deleted payments."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/payments")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<Page<PaymentResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }


    @Operation(
            summary = "Delete payment",
            description = "This endpoint will soft delete payment. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/payments/{idPayment}")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<PaymentResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                       @Parameter(description = "The id of the Payment to delete", example = "{{idPayment}}", required = true) @PathVariable Long idPayment,
                                                       @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idPayment, loginMember);
    }

    @Override
    protected AbstractDeleteService<PaymentAbstract> getService() {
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
