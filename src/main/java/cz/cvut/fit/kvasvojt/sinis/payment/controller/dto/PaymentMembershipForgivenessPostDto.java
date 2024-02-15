package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import lombok.Data;

@Data
public class PaymentMembershipForgivenessPostDto extends CreatedPostDto {

    private MembershipTypeEnum membershipType;

}
