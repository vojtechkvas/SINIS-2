package cz.cvut.fit.kvasvojt.sinis.modules.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityAndMemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CandidateResponseDto extends RecordableDeleteEntityAndMemberResponseDto {

    @Schema(example = "37")
    private Long idCandidate;

    @Schema(example = "200")
    private Integer onlineVoteCounter;

    private ElectionResponseDto election;
}
