package cz.cvut.fit.kvasvojt.sinis.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.printer.business.TransactionService;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.TransactionGetDto;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.TransactionPostDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class TransactionController extends AbstractDeleteAndMemberController<Transaction, TransactionGetDto, TransactionPostDto> {

    private final TransactionService transactionService;
    private final MemberService memberService;

    TransactionController(ModelMapper modelMapper, TransactionService transactionService, MemberService memberService) {
        super(modelMapper);
        this.transactionService = transactionService;
        this.memberService = memberService;
    }

    @Override
    @GetMapping("/members/{memberId}/transactions")
    public Iterable<TransactionGetDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(memberId, isNotDeleted);
    }


    @PostMapping("/members/{memberId}/transactions")
    public ResponseEntity<?> create(@Validated @RequestBody TransactionPostDto transactionPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Transaction newTransaction = convertToEntity(loginMember, transactionPostDto, memberId);

        newTransaction = this.transactionService.create(newTransaction);

        return new ResponseEntity<>(convertToDto(newTransaction), HttpStatus.CREATED);
    }

    protected Transaction convertToEntity(Member createdBy, TransactionPostDto dto, Long memberId) {

        Member member = this.memberService.getEntityById(memberId);

        Transaction newTransaction = convertToEntity(dto, createdBy);
        newTransaction.setMember(member);
        return newTransaction;
    }


    @Override
    @PatchMapping("/transactions/{transactionId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long transactionId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, transactionId, loginMember);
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
    protected Class<TransactionGetDto> getDtoClass() {
        return TransactionGetDto.class;
    }
}
