package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentMembershipForgivenessResponseDto extends RecordableDeleteEntityResponseDto {
    private Long idPaymentMembershipForgiveness;
    private MembershipWithoutPaymentMembershipForgivenessResponseDto membership;

}
