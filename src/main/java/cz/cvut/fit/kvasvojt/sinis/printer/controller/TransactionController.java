package cz.cvut.fit.kvasvojt.sinis.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.business.TransactionService;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.TransactionResponseDto;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.TransactionCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class TransactionController extends AbstractDeleteAndMemberController<Transaction, TransactionResponseDto, TransactionCreateDto> {

    private final TransactionService transactionService;
    private final MemberService memberService;

    TransactionController(ModelMapper modelMapper, TransactionService transactionService, MemberService memberService) {
        super(modelMapper);
        this.transactionService = transactionService;
        this.memberService = memberService;
    }

    @Override
    @GetMapping("/members/{memberId}/transactions")
    public Iterable<TransactionResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(memberId, isNotDeleted);
    }


    @PostMapping("/members/{memberId}/transactions")
    public ResponseEntity<?> create(@Validated @RequestBody TransactionCreateDto transactionCreateDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Transaction newTransaction = convertToEntity(loginMember, transactionCreateDto, memberId);

        newTransaction = this.transactionService.create(newTransaction);

        return new ResponseEntity<>(convertToDto(newTransaction), HttpStatus.CREATED);
    }

    protected Transaction convertToEntity(Member createdBy, TransactionCreateDto dto, Long memberId) {

        Member member = this.memberService.getEntityById(memberId);

        Transaction newTransaction = convertToEntity(dto, createdBy);
        newTransaction.setMember(member);
        return newTransaction;
    }


    @Override
    @PatchMapping("/transactions/{transactionId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long transactionId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, transactionId, loginMember);
    }

    @Override
    protected AbstractDeletedAndMemberService<Transaction> getService() {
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
