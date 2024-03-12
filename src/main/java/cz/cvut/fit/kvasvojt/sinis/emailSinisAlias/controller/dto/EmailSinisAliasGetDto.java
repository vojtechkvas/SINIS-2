package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedAndMemberGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class EmailSinisAliasGetDto extends CreatedDeletedAndMemberGetDto {

    private Long idEmailSinisAlias;
    private String email;

}
