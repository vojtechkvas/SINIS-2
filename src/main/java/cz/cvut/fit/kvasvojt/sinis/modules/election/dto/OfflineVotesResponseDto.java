package cz.cvut.fit.kvasvojt.sinis.modules.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class OfflineVotesResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "1")
    private Long idOfflineVotes;

    private CandidateResponseDto candidate;

    @Schema(example = "1")
    private Integer voteCounter;

    @Schema(example = "1")
    private Integer priorityForResultOrder;
}
