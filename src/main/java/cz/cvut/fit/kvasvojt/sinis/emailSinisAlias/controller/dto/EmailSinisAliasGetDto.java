package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;

@Data
public class EmailSinisAliasGetDto extends CreatedDeletedGetDto {

    private String email;
   private MemberGetDto member;

}
