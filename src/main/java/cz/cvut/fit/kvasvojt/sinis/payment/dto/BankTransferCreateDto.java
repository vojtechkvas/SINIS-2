package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class BankTransferCreateDto extends PaymentCreateDto {

    @Schema(example = "{{idMember}}")
    @PositiveOrZero(message = "Variable cannot be negative.")
    private int variable;

    @Schema(example = "1")
    @PositiveOrZero(message = "Specific cannot be negative.")
    private int specific;

    @Schema(example = "40")
    @PositiveOrZero(message = "Constant cannot be negative.")
    private int constant;

    @Schema(example = "{{randomChars}}")
    @NotBlank(message = "Bank transaction id cannot be blank.")
    private String bankTransactionId;

    @Schema(example = "{}")
    @NotBlank(message = "Transaction info JSON cannot be blank.")
    private String transactionInfoJson;

    @Schema(example = "note ")
    private String note;
}
