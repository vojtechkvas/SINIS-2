package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentResponseDto extends CreatedDeletedResponseDto {
    private Long idPayment;
    private Integer sum;
    private String note;

    //   private List<PaymentMappingResponseDto> paymentMappings;
}
