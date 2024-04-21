package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentMappingTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreditCardCreateDto extends PaymentCreateDto {

    @NotBlank(message = "MerchantId cannot be blank.")
    @Schema(example = "{{$randomInt}}")
    private String merchantId;

    @NotBlank(message = "OrderId cannot be blank.")
    @Schema(example = "{{$randomInt}}")
    private String orderId;

    @NotNull(message = "Status cannot be blank.")
    @Schema(example = "PENDING")
    private PaymentStatusEnum status;

    @NotBlank(message = "StatusDescription cannot be blank.")
    @Schema(example = "StatusDescription cannot be blank.")
    private String statusDescription;

    @NotNull(message = "PaymentStart cannot be blank.")
    @Schema(example = "3024-04-15T18:36:06")
    private LocalDateTime paymentStart;

    @NotNull(message = "mappedTo cannot be blank.")
    @Schema(example = "MEMBERSHIP")
    private PaymentMappingTypeEnum mappedTo;

    @PositiveOrZero(message = "id_member cannot be negative.")
    @Schema(example = "0")
    private int idMember;
}
