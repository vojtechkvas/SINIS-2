package cz.cvut.fit.kvasvojt.sinis.modules.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityAndMemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CommissarResponseDto extends RecordableDeleteEntityAndMemberResponseDto {

    @Schema(example = "36")
    private Long idCommissar;

    private ElectionResponseDto election;
}
