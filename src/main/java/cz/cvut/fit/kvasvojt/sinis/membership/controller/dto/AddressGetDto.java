package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;

@Data
public class AddressGetDto extends CreatedDeletedGetDto {
    private CountryDto country;
    private MemberGetDto member;
}
