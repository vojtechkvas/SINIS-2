package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentMappingTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentStatusEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreditCardUpdateDto extends PaymentCreateDto {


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

    @NotNull(message = "mappedTo cannot be blank.")
    private PaymentMappingTypeEnum mappedTo;

    @PositiveOrZero(message = "id_member cannot be negative.")
    private int idMember;
}
