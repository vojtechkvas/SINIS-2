package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.CreatedDeletedAndMemberResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class EmailSinisAliasResponseDto extends CreatedDeletedAndMemberResponseDto {

    private Long idEmailSinisAlias;
    private String email;

}
