package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedResponseDto;
import lombok.Data;

import java.util.List;

@Data
public class PaymentMappingResponseDto extends CreatedDeletedResponseDto {

    private Long idPaymentMapping;
    private PaymentResponseDto payment;
    private Boolean automatic;
    private List<MembershipResponseDto> memberships;
}
