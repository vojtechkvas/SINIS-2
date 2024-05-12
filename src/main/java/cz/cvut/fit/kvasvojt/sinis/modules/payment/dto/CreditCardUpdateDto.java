package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.PaymentMappingTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.PaymentStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class CreditCardUpdateDto extends PaymentCreateDto {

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
    @Schema(example = "2023-12-14T12:00:00Z")
    private LocalDateTime paymentStart;

    @NotNull(message = "mappedTo cannot be blank.")
    @Schema(example = "MEMBERSHIP")
    private PaymentMappingTypeEnum mappedTo;

    @PositiveOrZero(message = "id_member cannot be negative.")
    @Schema(example = "0")
    private int idMember;
}
