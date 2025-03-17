package cz.cvut.fit.kvasvojt.sinis.modules.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.BankTransferService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.BankTransfer;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.BankTransferCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.BankTransferResponseDto;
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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "Payment")
@RestController
public class BankTransferController extends AbstractDeleteController<BankTransfer, BankTransferResponseDto, BankTransferCreateDto> {

    private final BankTransferService bankTransferService;

    public BankTransferController(ModelMapper modelMapper, BankTransferService bankTransferService) {
        super(modelMapper);
        this.bankTransferService = bankTransferService;
    }

    @Operation(
            summary = "Get all bank transfers",
            description = "This endpoint return bank transfers. Endpoint can filter out deleted bank transfers."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/bank-transfers")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<Page<BankTransferResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }


    @Operation(
            summary = "Create bank transfer",
            description = "Create bank transfer and try to link it to membership or translate."
    )
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"BankTransfer already exist with this bank transaction id.\"}")))
    @Transactional
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/bank-transfers")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<BankTransferResponseDto> create(@Validated @RequestBody BankTransferCreateDto bankTransferCreateDto, @AuthenticationPrincipal Member loginMember) {

        BankTransfer newBankTransfer = convertToEntity(bankTransferCreateDto, loginMember);

        newBankTransfer = this.bankTransferService.create(newBankTransfer);

        this.bankTransferService.mappedPayment(newBankTransfer);

        return new ResponseEntity<>(convertToDto(newBankTransfer), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete bank transfer",
            description = "This endpoint will soft delete bank transfer. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/bank-transfers/{idBankTransfer}")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<BankTransferResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                            @Parameter(description = "The id of the BankTransfer to delete", example = "{{idBankTransfer}}", required = true) @PathVariable Long idBankTransfer,
                                                            @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idBankTransfer, loginMember);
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
    protected Class<BankTransferResponseDto> getDtoClass() {
        return BankTransferResponseDto.class;
    }
}
