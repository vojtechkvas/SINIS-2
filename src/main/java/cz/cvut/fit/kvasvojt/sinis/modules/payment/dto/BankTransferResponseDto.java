package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class BankTransferResponseDto extends PaymentResponseDto {

    @Schema(example = "{{idMember}}")
    private int variable;

    @Schema(example = "1")
    private int specific;

    @Schema(example = "40")
    private int constant;

    @Schema(example = "{{randomChars}}")
    private String bankTransactionId;

    @Schema(example = "{}")
    private String transactionInfoJson;

    @Schema(example = "note ")
    private String note;
}
