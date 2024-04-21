package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentMappingTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class CreditCardResponseDto extends PaymentResponseDto {
    @Schema(example = "405")
    private String merchantId;
    @Schema(example = "981")
    private String orderId;
    @Schema(example = "PENDING")
    private PaymentStatusEnum status;
    @Schema(example = "StatusDescription cannot be blank.")
    private String statusDescription;
    @Schema(example = "3024-04-15T18:36:06")
    private LocalDateTime paymentStart;
    @Schema(example = "MEMBERSHIP")
    private PaymentMappingTypeEnum mappedTo;
    @Schema(example = "0")
    private int idMember;
}
