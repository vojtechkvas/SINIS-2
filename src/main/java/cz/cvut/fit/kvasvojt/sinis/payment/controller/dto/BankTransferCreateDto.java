package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BankTransferCreateDto extends PaymentCreateDto {

    @NotBlank(message = "Variable cannot be blank.")
    private String variable;

    @NotBlank(message = "Specific cannot be blank.")
    private String specific;

    @NotBlank(message = "Constant cannot be blank.")
    private String constant;

    @NotBlank(message = "Bank transaction id cannot be blank.")
    private String bankTransactionId;

    @NotBlank(message = "Transaction info JSON cannot be blank.")
    private String transactionInfoJson;
}
