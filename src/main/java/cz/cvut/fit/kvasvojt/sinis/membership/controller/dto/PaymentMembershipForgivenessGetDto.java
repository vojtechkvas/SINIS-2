package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import lombok.Data;

@Data
public class PaymentMembershipForgivenessGetDto extends CreatedDeletedGetDto {

    private MembershipGetDtoWithoutPaymentMembershipForgivenessGetDto membership;

}
