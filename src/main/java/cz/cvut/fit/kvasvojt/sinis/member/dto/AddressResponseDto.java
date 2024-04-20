package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityAndMemberResponseDto;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperties;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class AddressResponseDto extends RecordableDeleteEntityAndMemberResponseDto  {

    @Schema(defaultValue = "953")
    private Long idAddress;
    private CountryDto country;
    private MemberResponseDto member;

    @Schema(defaultValue = "Kolín")
    private String city;

    @Schema(defaultValue = "Pražská")
    private String street;

    @Schema(defaultValue = "10")
    private int streetNumber;
}
