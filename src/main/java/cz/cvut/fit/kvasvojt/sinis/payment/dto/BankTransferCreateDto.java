package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class BankTransferCreateDto extends PaymentCreateDto {

    @PositiveOrZero(message = "Variable cannot be negative.")
    private int variable;

    @PositiveOrZero(message = "Specific cannot be negative.")
    private int specific;

    @PositiveOrZero(message = "Constant cannot be negative.")
    private int constant;

    @NotBlank(message = "Bank transaction id cannot be blank.")
    private String bankTransactionId;

    @NotBlank(message = "Transaction info JSON cannot be blank.")
    private String transactionInfoJson;

    @NotBlank(message = "Note cannot be blank.")
    private String note;
}
