package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentMembershipForgivenessGetDto extends CreatedDeletedGetDto {
    private Long idPaymentMembershipForgiveness;
    private MembershipGetDtoWithoutPaymentMembershipForgivenessGetDto membership;

}
