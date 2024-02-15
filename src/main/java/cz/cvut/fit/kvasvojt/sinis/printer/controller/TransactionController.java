package cz.cvut.fit.kvasvojt.sinis.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.printer.business.TransactionService;
import cz.cvut.fit.kvasvojt.sinis.printer.business.exception.PrinterTransactionBalance;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.TransactionGetDto;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.TransactionPostDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class TransactionController extends AbstractDeleteController<Transaction, TransactionGetDto, TransactionPostDto> {

    private final TransactionService transactionService;
    private final MemberService memberService;

    TransactionController(ModelMapper modelMapper, TransactionService transactionService, MemberService memberService) {
        super(modelMapper);
        this.transactionService = transactionService;
        this.memberService = memberService;
    }

    @GetMapping("/members/{memberId}/transactions")
    List<TransactionGetDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(transactionService.readByMemberId(memberId, isDeletionRequested));
    }


    @PostMapping("/members/{memberId}/transactions")
    public ResponseEntity<?> create(@Validated @RequestBody TransactionPostDto transactionPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {
        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }


        Transaction newTransaction = convertToEntity(loginMember, transactionPostDto, memberOptional.get());

        try {
            newTransaction = this.transactionService.create(newTransaction, memberOptional.get());
        } catch (PrinterTransactionBalance e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }


        return new ResponseEntity<>(convertToDto(newTransaction), HttpStatus.CREATED);
    }

    protected Transaction convertToEntity(Member createdBy, TransactionPostDto dto, Member member) {
        Transaction newTransaction = modelMapper.map(dto, getEntityClass());
        newTransaction.setCreatedBy(createdBy);
        newTransaction.setMember(member);
        return newTransaction;
    }


    @Override
    @PatchMapping("/transactions/{transactionId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long transactionId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, transactionId, loginMember);
    }

    @Override
    protected AbstractDeleteService<Transaction> getService() {
        return transactionService;
    }


    @Override
    protected Class<Transaction> getEntityClass() {
        return Transaction.class;
    }

    @Override
    protected Class<TransactionGetDto> getDtoClass() {
        return TransactionGetDto.class;
    }
}
