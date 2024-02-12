package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import lombok.Data;

@Data
public class PaymentMembershipForgivenessPostDto extends CreatedPostDto {

    private MembershipTypeEnum membershipType;

}
