package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.CreditCardService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.CreditCard;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.CreditCardCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.CreditCardResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class CreditCardController extends AbstractDeleteController<CreditCard, CreditCardResponseDto, CreditCardCreateDto> {

    private final CreditCardService creditCardService;

    CreditCardController(ModelMapper modelMapper, CreditCardService creditCardService) {
        super(modelMapper);
        this.creditCardService = creditCardService;
    }

    @Override
    @GetMapping("/credit-card-payments")
    @PreAuthorize("@paymentAuthorization.isAccountant(authentication)")
    public Iterable<CreditCardResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @PostMapping("/credit-card-payments")
    @PreAuthorize("@paymentAuthorization.isAccountant(authentication)")
    public ResponseEntity<?> create(@Validated @RequestBody CreditCardCreateDto creditCardCreateDto, @AuthenticationPrincipal Member loginMember) {
        CreditCard newCreditCard = convertToEntity(creditCardCreateDto);

        newCreditCard = this.creditCardService.createWithMapping(newCreditCard, loginMember);

        return new ResponseEntity<>(convertToDto(newCreditCard), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/credit-card-payments/{idCreditCardPayment}")
    @PreAuthorize("@paymentAuthorization.isAccountant(authentication)")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long idCreditCardPayment, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, idCreditCardPayment, loginMember);
    }


    @Override
    protected AbstractDeletedService<CreditCard> getService() {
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
