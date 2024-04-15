package cz.cvut.fit.kvasvojt.sinis.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.printer.business.TransactionService;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import cz.cvut.fit.kvasvojt.sinis.printer.dto.TransactionCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.dto.TransactionResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
public class TransactionController extends AbstractMemberController<Transaction, TransactionResponseDto, TransactionCreateDto> {

    private final TransactionService transactionService;

    TransactionController(ModelMapper modelMapper, TransactionService transactionService, MemberService memberService) {
        super(modelMapper, memberService);
        this.transactionService = transactionService;
    }

    @Override
    @GetMapping("/members/{idMember}/transactions")
    @PreAuthorize("@myAuthorization.isNetAdminOrAccountant(authentication)")
    public Collection<TransactionResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(idMember, isNotDeleted);
    }


    @PostMapping("/transactions")
    @PreAuthorize("@myAuthorization.isNetAdminOrAccountant(authentication)")
    public ResponseEntity<TransactionResponseDto> create(@Validated @RequestBody TransactionCreateDto transactionCreateDto, @AuthenticationPrincipal Member loginMember) {

        Transaction newTransaction = convertToEntity(transactionCreateDto, loginMember);

        newTransaction = this.transactionService.create(newTransaction);

        return new ResponseEntity<>(convertToDto(newTransaction), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/transactions/{idTransaction}")
    @PreAuthorize("@myAuthorization.isNetAdminOrAccountant(authentication)")
    public ResponseEntity<TransactionResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long idTransaction, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idTransaction, loginMember);
    }

    @Override
    protected AbstractMemberService<Transaction> getService() {
        return transactionService;
    }


    @Override
    protected Class<Transaction> getEntityClass() {
        return Transaction.class;
    }

    @Override
    protected Class<TransactionResponseDto> getDtoClass() {
        return TransactionResponseDto.class;
    }
}
