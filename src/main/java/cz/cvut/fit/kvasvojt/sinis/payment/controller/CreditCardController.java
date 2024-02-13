package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.MemberAlreadyHasValidMembership;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.CreditCardService;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.CreditCardGetDto;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.CreditCardPostDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.CreditCard;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CreditCardController extends AbstractDeleteController<CreditCard, CreditCardGetDto, CreditCardPostDto> {

    private final CreditCardService creditCardService;

    CreditCardController(ModelMapper modelMapper, CreditCardService creditCardService) {
        super(modelMapper);
        this.creditCardService = creditCardService;
    }

    @GetMapping("/credit-card-payments")
    List<CreditCardGetDto> getAll(@RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(creditCardService.readAll(isDeletionRequested));
    }

    @PostMapping("/credit-card-payments")
    public ResponseEntity<?> create(@Validated @RequestBody CreditCardPostDto creditCardPostDto, @AuthenticationPrincipal Member loginMember) {
        CreditCard newCreditCard = convertToEntity(creditCardPostDto);


        try {
            newCreditCard = this.creditCardService.createWithMapping(newCreditCard, loginMember);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("BankTransactionId already exist.");
        }catch (MemberAlreadyHasValidMembership e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }

        return new ResponseEntity<>(convertToDto(newCreditCard), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/credit-card-payments/{creditCardPaymentId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long creditCardPaymentId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, creditCardPaymentId, loginMember);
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
    protected Class<CreditCardGetDto> getDtoClass() {
        return CreditCardGetDto.class;
    }
}
