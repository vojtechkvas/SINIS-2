package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityAndMemberResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class EmailSinisAliasResponseDto extends RecordableDeleteEntityAndMemberResponseDto {

    private Long idEmailSinisAlias;
    private String email;

}
