package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MembershipGetDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;

import java.util.List;

@Data
public class PaymentMappingGetDto extends CreatedDeletedGetDto {

    private PaymentGetDto payment;
    private Boolean automatic;
    private List<MembershipGetDto> memberships;
}
