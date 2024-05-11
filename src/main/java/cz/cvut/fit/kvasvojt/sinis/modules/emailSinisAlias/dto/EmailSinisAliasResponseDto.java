package cz.cvut.fit.kvasvojt.sinis.modules.emailSinisAlias.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityAndMemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class EmailSinisAliasResponseDto extends RecordableDeleteEntityAndMemberResponseDto {

    @Schema(example = "1")
    private Long idEmailSinisAlias;
    @Schema(example = "Furman58@sin.cvut.cz")
    private String email;

}
