package cz.cvut.fit.kvasvojt.sinis.modules.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.business.TransactionService;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Transaction;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.dto.TransactionCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.dto.TransactionResponseDto;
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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "Printer")
@RestController
public class TransactionController extends AbstractMemberController<Transaction, TransactionResponseDto, TransactionCreateDto> {

    private final TransactionService transactionService;

    TransactionController(ModelMapper modelMapper, TransactionService transactionService, MemberService memberService) {
        super(modelMapper, memberService);
        this.transactionService = transactionService;
    }

    @Operation(
            summary = "Get all transactions related to member",
            description = "This endpoint return transactions related to member. Endpoint can filter out deleted transactions."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/members/{idMember}/transactions")
    @PreAuthorize("@myAuthorization.isNetAdminOrAccountant(authentication)")
    public ResponseEntity<Page<TransactionResponseDto>> getAllByMemberId(
            @PathVariable Long idMember,
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            Map<String, String> filterParams,
            @RequestParam(required = false, defaultValue = "sort=createdAt,DESC")
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAllByMemberId(idMember, isNotDeleted, filterParams, pageable);
    }

    @Operation(
            summary = "Create transaction",
            description = "Create transaction and link it to member."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"Not enough credit: 0\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/transactions")
    @PreAuthorize("@myAuthorization.isNetAdminOrAccountant(authentication)")
    public ResponseEntity<TransactionResponseDto> create(@Validated @RequestBody TransactionCreateDto transactionCreateDto, @AuthenticationPrincipal Member loginMember) {

        Transaction newTransaction = convertToEntity(transactionCreateDto, loginMember);

        newTransaction = this.transactionService.create(newTransaction);

        return new ResponseEntity<>(convertToDto(newTransaction), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete transaction",
            description = "This endpoint will soft delete transaction. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/transactions/{idTransaction}")
    @PreAuthorize("@myAuthorization.isNetAdminOrAccountant(authentication)")
    public ResponseEntity<TransactionResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                           @Parameter(description = "The id of the Transaction to delete", example = "{{idTransaction}}", required = true) @PathVariable Long idTransaction,
                                                           @AuthenticationPrincipal Member loginMember) {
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
