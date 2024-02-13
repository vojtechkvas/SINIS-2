package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;

@Data
public class PaymentGetDto extends CreatedDeletedGetDto {
    private Integer sum;
    private String note;

 //   private List<PaymentMappingGetDto> paymentMappings;
}
