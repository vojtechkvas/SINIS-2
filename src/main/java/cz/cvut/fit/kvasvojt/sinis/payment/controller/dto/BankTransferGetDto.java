package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import lombok.Data;

@Data
public class BankTransferGetDto extends PaymentGetDto {
    private String variable;
    private String specific;
    private String constant;
    private String bankTransactionId;
    private String transactionInfoJson;
}
