package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.CountryDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import lombok.Data;

@Data
public class CreditCardGetDto extends PaymentGetDto {
    private CountryDto country;
    private MemberGetDto member;
}
