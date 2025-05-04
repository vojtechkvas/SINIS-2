package cz.cvut.fit.kvasvojt.sinis.modules.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.PaymentMembershipForgivenessService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentMembershipForgiveness;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.PaymentMembershipForgivenessCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.PaymentMembershipForgivenessResponseDto;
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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Map;

@Tag(name = "Payment")
@RestController
@Validated
public class PaymentMembershipForgivenessController extends AbstractDeleteController<PaymentMembershipForgiveness, PaymentMembershipForgivenessResponseDto, PaymentMembershipForgivenessCreateDto> {


    private final PaymentMembershipForgivenessService paymentMembershipForgivenessService;


    PaymentMembershipForgivenessController(PaymentMembershipForgivenessService paymentMembershipForgivenessService, ModelMapper modelMapper) {
        super(modelMapper);
        this.paymentMembershipForgivenessService = paymentMembershipForgivenessService;
    }


    @Operation(
            summary = "Get all payment membership forgivenesses",
            description = "This endpoint return all payment membership forgivenesses. Endpoint can filter out deleted payment mappings."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/payment-membership-forgivenesses")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<Page<PaymentMembershipForgivenessResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }
/*

    @Operation(
            summary = "Get all payment membership forgivenesses related to member",
            description = "This endpoint return payment membership forgivenesses related to member. Endpoint can filter out deleted payment membership forgivenesses."
    )
    @Parameter(name = "idMember", description = "The id of the Member", example = "{{idMember}}")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/members/{idMember}/payment-membership-forgivenesses")
    @PreAuthorize("@myAuthorization.isAccountantOrOwner(authentication, #idMember)")
    public ResponseEntity<Page<PaymentMembershipForgivenessResponseDto>> getAllByMemberId(

            @PathVariable Long idMember,
            @RequestParam(required = false) Map<String, String> filterParams,

            @PageableDefault(page = 0, size = 20, sort = "idMembership", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        Page<PaymentMembershipForgiveness> itemPage = paymentMembershipForgivenessService.getByMemberIdDeletableUsingMembership(idMember, false, filterParams, pageable);
        Page<PaymentMembershipForgivenessResponseDto> itemDTOPage = itemPage.map(this::convertToDto);
        return ResponseEntity.ok(itemDTOPage);
    }
    */

    @Operation(
            summary = "Get all payment membership forgivenesses related to member",
            description = "This endpoint return payment membership forgivenesses related to member. Endpoint can filter out deleted payment membership forgivenesses."
    )
    @Parameter(name = "idMember", description = "The id of the Member", example = "{{idMember}}")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/members/{idMember}/payment-membership-forgivenesses")
    public Collection<PaymentMembershipForgivenessResponseDto> getAll(@PathVariable Long idMember) {
        return convertManyToDTO(paymentMembershipForgivenessService.getByMembershipMemberId(idMember));
    }

    @Operation(
            summary = "Create payment membership forgivenesses",
            description = "Create payment membership forgivenesses and link it to member."
    )
    @Transactional
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/payment-membership-forgivenesses")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<PaymentMembershipForgivenessResponseDto> create(@RequestBody PaymentMembershipForgivenessCreateDto paymentMembershipWaivedCreateDto, @AuthenticationPrincipal Member loginMember) {

        PaymentMembershipForgiveness paymentMembershipWaived = paymentMembershipForgivenessService.create(paymentMembershipWaivedCreateDto, loginMember);

        return new ResponseEntity<>(convertToDto(paymentMembershipWaived), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete payment membership forgivenesses",
            description = "This endpoint will soft delete payment membership forgivenesses. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/payment-membership-forgivenesses/{idPaymentMembershipForgiveness}")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<PaymentMembershipForgivenessResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                                            @Parameter(description = "The id of the PaymentMembershipForgiveness to delete", example = "{{idPaymentMembershipForgiveness}}", required = true) @PathVariable Long idPaymentMembershipForgiveness,
                                                                            @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idPaymentMembershipForgiveness, loginMember);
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
    protected Class<PaymentMembershipForgivenessResponseDto> getDtoClass() {
        return PaymentMembershipForgivenessResponseDto.class;
    }
}
