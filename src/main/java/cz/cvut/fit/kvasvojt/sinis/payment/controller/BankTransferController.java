package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.MemberAlreadyHasValidMembership;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.payment.business.BankTransferService;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.BankTransferGetDto;
import cz.cvut.fit.kvasvojt.sinis.payment.controller.dto.BankTransferPostDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.BankTransfer;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BankTransferController extends AbstractDeleteController<BankTransfer, BankTransferGetDto, BankTransferPostDto> {

    private final BankTransferService bankTransferService;

    BankTransferController(ModelMapper modelMapper, BankTransferService bankTransferService) {
        super(modelMapper);
        this.bankTransferService = bankTransferService;
    }

    @GetMapping("/bank-transfers")
    List<BankTransferGetDto> getAll( @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(bankTransferService.readAll(isDeletionRequested));
    }

    @PostMapping("/bank-transfers")
    public ResponseEntity<?> create(@Validated @RequestBody BankTransferPostDto bankTransferPostDto, @AuthenticationPrincipal Member loginMember) {
        BankTransfer newBankTransfer = convertToEntity(bankTransferPostDto);


        try {
            newBankTransfer = this.bankTransferService.createWithMapping(newBankTransfer, loginMember);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("BankTransactionId already exist.");
        }catch (MemberAlreadyHasValidMembership e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }

        return new ResponseEntity<>(convertToDto(newBankTransfer), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/bank-transfers/{bankTransferId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long bankTransferId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, bankTransferId, loginMember);
    }

    @Override
    protected AbstractDeleteService<BankTransfer> getService() {
        return bankTransferService;
    }

    @Override
    protected Class<BankTransfer> getEntityClass() {
        return BankTransfer.class;
    }

    @Override
    protected Class<BankTransferGetDto> getDtoClass() {
        return BankTransferGetDto.class;
    }
}
