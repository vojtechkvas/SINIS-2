package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentMembershipForgivenessResponseDto extends CreatedDeletedResponseDto {
    private Long idPaymentMembershipForgiveness;
    private MembershipWithoutPaymentMembershipForgivenessResponseDto membership;

}
