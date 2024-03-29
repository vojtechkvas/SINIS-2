package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import lombok.Data;

@Data
public class BankTransferResponseDto extends PaymentResponseDto {

    private int variable;
    private int specific;
    private int constant;

    private String bankTransactionId;
    private String transactionInfoJson;

    private String note;
}
