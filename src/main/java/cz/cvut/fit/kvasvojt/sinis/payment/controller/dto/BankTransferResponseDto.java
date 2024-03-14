package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import lombok.Data;

@Data
public class BankTransferResponseDto extends PaymentResponseDto {
    private String variable;
    private String specific;
    private String constant;
    private String bankTransactionId;
    private String transactionInfoJson;
}
