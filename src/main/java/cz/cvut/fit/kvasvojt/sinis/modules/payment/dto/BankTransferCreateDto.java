package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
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
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String bankTransactionId;

    @Schema(example = "{}")
    @NotBlank(message = "Transaction info JSON cannot be blank.")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String transactionInfoJson;

    @Schema(example = "note ")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String note;
}
