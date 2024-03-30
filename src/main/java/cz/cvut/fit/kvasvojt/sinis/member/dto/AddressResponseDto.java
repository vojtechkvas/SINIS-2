package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class AddressResponseDto extends CreatedDeletedResponseDto {

    private Long idAddress;
    private CountryDto country;
    private MemberResponseDto member;
    private String city;
    private String street;
    private int streetNumber;
}
