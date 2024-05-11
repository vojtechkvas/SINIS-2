package cz.cvut.fit.kvasvojt.sinis.modules.fitness.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class FitnessCardResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "{{idFitnessCard}}")
    private Long idFitnessCard;

    @Schema(example = "{{randomChars}}")
    private String cardPrint;

    private MemberResponseDto member;

}
