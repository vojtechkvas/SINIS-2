package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.BankTransferService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.BankTransfer;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.BankTransferCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.BankTransferResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class BankTransferController extends AbstractDeleteController<BankTransfer, BankTransferResponseDto, BankTransferCreateDto> {

    private final BankTransferService bankTransferService;

    public BankTransferController(ModelMapper modelMapper, BankTransferService bankTransferService) {
        super(modelMapper);
        this.bankTransferService = bankTransferService;
    }

    @Override
    @GetMapping("/bank-transfers")
    @PreAuthorize("@paymentAuthorization.isAccountant(authentication)")
    public Iterable<BankTransferResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @PostMapping("/bank-transfers")
    @PreAuthorize("@paymentAuthorization.isAccountant(authentication)")
    public ResponseEntity<?> create(@Validated @RequestBody BankTransferCreateDto bankTransferCreateDto, @AuthenticationPrincipal Member loginMember) {
        BankTransfer newBankTransfer = convertToEntity(bankTransferCreateDto);

        newBankTransfer = this.bankTransferService.createWithMapping(newBankTransfer, loginMember);

        return new ResponseEntity<>(convertToDto(newBankTransfer), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/bank-transfers/{idBankTransfer}")
    @PreAuthorize("@paymentAuthorization.isAccountant(authentication)")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long idBankTransfer, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, idBankTransfer, loginMember);
    }

    @Override
    protected AbstractDeletedService<BankTransfer> getService() {
        return bankTransferService;
    }

    @Override
    protected Class<BankTransfer> getEntityClass() {
        return BankTransfer.class;
    }

    @Override
    protected Class<BankTransferResponseDto> getDtoClass() {
        return BankTransferResponseDto.class;
    }
}
