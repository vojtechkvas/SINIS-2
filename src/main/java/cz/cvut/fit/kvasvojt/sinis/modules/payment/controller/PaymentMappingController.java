package cz.cvut.fit.kvasvojt.sinis.modules.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.PaymentMappingService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.PaymentService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.PaymentMappingCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.PaymentMappingResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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

import java.util.Collection;
import java.util.Map;

@Tag(name = "Payment")
@RestController
public class PaymentMappingController extends AbstractDeleteController<PaymentMapping, PaymentMappingResponseDto, PaymentMappingResponseDto> {


    private final PaymentMappingService paymentMappingService;

    private final PaymentService paymentService;


    PaymentMappingController(PaymentMappingService paymentMappingService, ModelMapper modelMapper, PaymentService paymentService) {
        super(modelMapper);
        this.paymentMappingService = paymentMappingService;
        this.paymentService = paymentService;
    }

    @Operation(
            summary = "Get all payment mappings",
            description = "This endpoint return all payment mappings. Endpoint can filter out deleted payment mappings."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/payment-mappings")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<Page<PaymentMappingResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }


    @Operation(
            summary = "Get all payment mappings related to member",
            description = "This endpoint return payment mappings related to member. Endpoint can filter out deleted payment mappings."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @Parameter(description = "Flag to indicate if deleted member should be excluded", example = "false", name = "isDeletionRequested")
    @Parameter(name = "idMember", description = "The id of the Member", example = "{{idMember}}")
    @GetMapping("/members/{idMember}/payment-mappings")
    @PreAuthorize("@myAuthorization.isAccountantOrOwner(authentication, #idMember)")
    public Collection<PaymentMappingResponseDto> getAllByMemberId(
            @PathVariable Long idMember,
            @RequestParam(required = false, defaultValue = "true", name = "isDeletionRequested") boolean isDeletionRequested
    ) {
        return convertManyToDTO(paymentMappingService.getByMemberId(idMember, isDeletionRequested));
    }

    @Operation(
            summary = "Create payment mapping",
            description = "Create payment mapping and link it to member."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\": \"Unable to map deleted payment.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/payment-mappings")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<PaymentMappingResponseDto> create(@Validated @RequestBody PaymentMappingCreateDto paymentMappingCreateDto, @AuthenticationPrincipal Member loginMember) {

        PaymentAbstract payment = this.paymentService.getEntityById(paymentMappingCreateDto.getIdPayment());
        PaymentMapping newAPaymentMapping = paymentMappingService.create(loginMember, paymentMappingCreateDto, payment);
        newAPaymentMapping = paymentMappingService.getEntityById(newAPaymentMapping.getIdPaymentMapping());

        return new ResponseEntity<>(convertToDto(newAPaymentMapping), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete payment mapping",
            description = "This endpoint will soft delete payment mapping. In another words it will fill attributes related to deletion."
    )
    @Override
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/payment-mappings/{idPaymentMapping}")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<PaymentMappingResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                              @Parameter(description = "The id of the PaymentMapping to delete", example = "{{idPaymentMapping}}", required = true) @PathVariable Long idPaymentMapping,
                                                              @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idPaymentMapping, loginMember);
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
    protected Class<PaymentMappingResponseDto> getDtoClass() {
        return PaymentMappingResponseDto.class;
    }


}
