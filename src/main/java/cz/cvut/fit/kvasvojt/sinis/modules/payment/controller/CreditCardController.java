package cz.cvut.fit.kvasvojt.sinis.modules.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.CreditCardService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.exception.CannotUpdateCreditCardPaymentException;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.CreditCard;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.PaymentStatusEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.CreditCardCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.CreditCardResponseDto;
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

import java.util.Map;

@Tag(name = "Payment")
@RestController
public class CreditCardController extends AbstractDeleteController<CreditCard, CreditCardResponseDto, CreditCardCreateDto> {

    private final CreditCardService creditCardService;

    CreditCardController(ModelMapper modelMapper, CreditCardService creditCardService) {
        super(modelMapper);
        this.creditCardService = creditCardService;
    }

    @Operation(
            summary = "Get all credit card payments",
            description = "This endpoint return credit card payments. Endpoint can filter out deleted credit card payments."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/credit-card-payments")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<Page<CreditCardResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }


    @Operation(
            summary = "Create credit card payments",
            description = "Create credit card payments and link it to member."
    )
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\": \"Cannot create credit card because merchantId already exist.\"}")))
    @Transactional
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/credit-card-payments")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<CreditCardResponseDto> create(@Validated @RequestBody CreditCardCreateDto creditCardCreateDto, @AuthenticationPrincipal Member loginMember) {
        CreditCard newCreditCard = convertToEntity(creditCardCreateDto, loginMember);

        newCreditCard = this.creditCardService.create(newCreditCard);

        this.creditCardService.mappedPayment(newCreditCard);

        return new ResponseEntity<>(convertToDto(newCreditCard), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete credit card payment",
            description = "This endpoint will soft delete credit card payment. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/credit-card-payments/{idCreditCardPayment}")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<CreditCardResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                          @Parameter(description = "The id of the CreditCardPayment to delete", example = "{{idCreditCardPayment}}", required = true) @PathVariable Long idCreditCardPayment,
                                                          @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idCreditCardPayment, loginMember);
    }

    @Operation(
            summary = "Update credit card state",
            description = "This endpoint will update state credit card."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\": \"Cannot create credit card because merchantId already exist.\"}")))
    @Transactional
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/credit-card-payments/{idCreditCardPayment}")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<CreditCardResponseDto> deletion(@Validated @RequestBody CreditCardCreateDto creditCardCreateDto,
                                                          @Parameter(description = "The id of the CreditCardPayment to update", example = "{{idCreditCardPayment}}", required = true) @PathVariable Long idCreditCardPayment,
                                                          @AuthenticationPrincipal Member loginMember) {

        CreditCard existingCreditCard = this.creditCardService.getNotDeletedEntityById(idCreditCardPayment);

        CreditCard updateCreditCard = updateEntity(creditCardCreateDto, existingCreditCard);

        updateCreditCard = creditCardService.update(updateCreditCard);
        creditCardService.mappedPayment(updateCreditCard);

        return new ResponseEntity<>(convertToDto(updateCreditCard), HttpStatus.OK);

    }

    private CreditCard updateEntity(CreditCardCreateDto updateCreditCard, CreditCard existingCreditCard) {

        if (existingCreditCard.getStatus() != PaymentStatusEnum.PENDING) {
            throw new CannotUpdateCreditCardPaymentException("Cannot update credit card payment, because already has final status.");
        }

        if (updateCreditCard.getStatus() == PaymentStatusEnum.PENDING) {
            throw new CannotUpdateCreditCardPaymentException("Cannot update credit card payment, to PENDING status.");
        }

        existingCreditCard.setStatus(updateCreditCard.getStatus());

        return existingCreditCard;


    }


    @Override
    protected AbstractDeleteService<CreditCard> getService() {
        return creditCardService;
    }

    @Override
    protected Class<CreditCard> getEntityClass() {
        return CreditCard.class;
    }

    @Override
    protected Class<CreditCardResponseDto> getDtoClass() {
        return CreditCardResponseDto.class;
    }
}
