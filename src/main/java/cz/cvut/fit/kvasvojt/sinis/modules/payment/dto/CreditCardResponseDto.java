package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.PaymentMappingTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.PaymentStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.PositiveOrZero;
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

    @Schema(example = "Status Description")
    private String statusDescription;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2025-02-18T18:36:06")
    private LocalDateTime paymentStart;

    @Schema(example = "MEMBERSHIP")
    private PaymentMappingTypeEnum mappedTo;

    @PositiveOrZero(message = "idMember cannot be negative.")
    @Schema(example = "0")
    private int idMember;
}
