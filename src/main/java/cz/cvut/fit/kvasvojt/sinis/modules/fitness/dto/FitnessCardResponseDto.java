package cz.cvut.fit.kvasvojt.sinis.modules.fitness.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class FitnessCardResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "2")
    private Long idFitnessCard;

    @Schema(example = "{{randomChars}}")
    private String cardPrint;

    private MemberResponseDto member;

}
