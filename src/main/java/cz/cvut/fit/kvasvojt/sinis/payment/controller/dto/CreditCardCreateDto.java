package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentStatusEnum;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreditCardCreateDto extends PaymentCreateDto {

    @NotBlank(message = "MerchantId cannot be blank.")
    private String merchantId;

    @NotBlank(message = "OrderId cannot be blank.")
    private String orderId;

    @NotNull(message = "Status cannot be blank.")
    private PaymentStatusEnum status;

    @NotBlank(message = "StatusDescription cannot be blank.")
    private String statusDescription;

    @NotNull(message = "PaymentStart cannot be blank.")
    private LocalDateTime paymentStart;
}
