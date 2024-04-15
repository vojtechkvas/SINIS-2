package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.business.CreditCardService;
import cz.cvut.fit.kvasvojt.sinis.payment.business.exception.CannotUpdateCreditCardPaymentException;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.CreditCard;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentStatusEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.CreditCardCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.CreditCardResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
public class CreditCardController extends AbstractDeleteController<CreditCard, CreditCardResponseDto, CreditCardCreateDto> {

    private final CreditCardService creditCardService;

    CreditCardController(ModelMapper modelMapper, CreditCardService creditCardService) {
        super(modelMapper);
        this.creditCardService = creditCardService;
    }

    @Override
    @GetMapping("/credit-card-payments")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public Collection<CreditCardResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @Transactional
    @PostMapping("/credit-card-payments")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<CreditCardResponseDto> create(@Validated @RequestBody CreditCardCreateDto creditCardCreateDto, @AuthenticationPrincipal Member loginMember) {
        CreditCard newCreditCard = convertToEntity(creditCardCreateDto, loginMember);

        newCreditCard = this.creditCardService.create(newCreditCard);

        this.creditCardService.mappedPayment(newCreditCard);

        return new ResponseEntity<>(convertToDto(newCreditCard), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/credit-card-payments/{idCreditCardPayment}")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<CreditCardResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long idCreditCardPayment, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idCreditCardPayment, loginMember);
    }

    @Transactional
    @PutMapping("/credit-card-payments/{idCreditCardPayment}")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<CreditCardResponseDto> deletion(@Validated @RequestBody CreditCardCreateDto creditCardCreateDto, @PathVariable Long idCreditCardPayment, @AuthenticationPrincipal Member loginMember) {

        CreditCard existingCreditCard = this.creditCardService.getNotDeletedEntityById(idCreditCardPayment);

        CreditCard updateCreditCard = updateEntity(creditCardCreateDto, existingCreditCard, loginMember);

        updateCreditCard = creditCardService.update(updateCreditCard);
        creditCardService.mappedPayment(updateCreditCard);

        return new ResponseEntity<>(convertToDto(updateCreditCard), HttpStatus.CREATED);

    }

    private CreditCard updateEntity(CreditCardCreateDto updateCreditCard, CreditCard existingCreditCard, Member loginMember) {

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
