package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentMembershipForgivenessResponseDto extends CreatedDeletedResponseDto {
    private Long idPaymentMembershipForgiveness;
    private MembershipWithoutPaymentMembershipForgivenessResponseDto membership;

}
