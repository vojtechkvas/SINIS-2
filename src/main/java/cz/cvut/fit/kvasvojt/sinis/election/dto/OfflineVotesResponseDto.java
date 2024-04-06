package cz.cvut.fit.kvasvojt.sinis.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import lombok.Data;

@Data
public class OfflineVotesResponseDto extends RecordableDeleteEntityResponseDto {

    private Long idOfflineVotes;
    private CandidateResponseDto candidate;
    private Integer voteCounter;
    private Integer priorityForResultOrder;
}
