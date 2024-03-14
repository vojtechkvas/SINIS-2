package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedCreateDto;
import lombok.Data;

@Data
public class PaymentMembershipForgivenessCreateDto extends CreatedCreateDto {

    private MembershipTypeEnum membershipType;

}
