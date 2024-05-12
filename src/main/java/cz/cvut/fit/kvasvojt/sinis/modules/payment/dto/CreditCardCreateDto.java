package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.PaymentMappingTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.PaymentStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class CreditCardCreateDto extends PaymentCreateDto {

    @NotBlank(message = "MerchantId cannot be blank.")
    @Schema(example = "{{$randomInt}}")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String merchantId;

    @NotBlank(message = "OrderId cannot be blank.")
    @Schema(example = "{{$randomInt}}")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String orderId;

    @NotNull(message = "Status cannot be blank.")
    @Schema(example = "PENDING")
    private PaymentStatusEnum status;

    @NotBlank(message = "StatusDescription cannot be blank.")
    @Schema(example = "Status Description")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String statusDescription;

    @NotNull(message = "PaymentStart cannot be blank.")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2025-02-18T18:36:06")
    private LocalDateTime paymentStart;

    @NotNull(message = "mappedTo cannot be blank.")
    @Schema(example = "MEMBERSHIP")
    private PaymentMappingTypeEnum mappedTo;

    @PositiveOrZero(message = "idMember cannot be negative.")
    @Schema(example = "0")
    private int idMember;
}
