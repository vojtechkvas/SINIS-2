package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class BankTransferResponseDto extends PaymentResponseDto {

    @Schema(defaultValue = "{{idMember}}")
    private int variable;

    @Schema(defaultValue = "1")
    private int specific;

    @Schema(defaultValue = "40")
    private int constant;

    @Schema(defaultValue = "{{randomChars}}")
    private String bankTransactionId;

    @Schema(defaultValue = "{}")
    private String transactionInfoJson;

    @Schema(defaultValue = "note ")
    private String note;
}
