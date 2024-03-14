package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.CreatedCreateDto;
import lombok.Data;

@Data
public class PaymentMembershipForgivenessCreateDto extends CreatedCreateDto {

    private MembershipTypeEnum membershipType;

}
