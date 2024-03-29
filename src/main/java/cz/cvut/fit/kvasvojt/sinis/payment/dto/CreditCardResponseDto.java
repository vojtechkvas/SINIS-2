package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentMappingTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentStatusEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class CreditCardResponseDto extends PaymentResponseDto {
    private String merchantId;
    private String orderId;
    private PaymentStatusEnum status;
    private String statusDescription;
    private LocalDateTime paymentStart;
    private PaymentMappingTypeEnum mappedTo;
    private int idMember;
}
