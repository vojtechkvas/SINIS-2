package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import lombok.Data;

import java.util.List;

@Data
public class PaymentMappingResponseDto extends RecordableDeleteEntityResponseDto {

    private Long idPaymentMapping;
    private PaymentResponseDto payment;
    private Boolean automatic;
    private List<MembershipResponseDto> memberships;
}
