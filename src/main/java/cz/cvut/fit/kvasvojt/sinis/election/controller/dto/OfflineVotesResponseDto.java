package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedResponseDto;
import lombok.Data;

@Data
public class OfflineVotesResponseDto extends CreatedDeletedResponseDto {

    private Long idOfflineVotes;
    private CandidateResponseDto candidate;
    private Integer voteCounter;
    private Integer priorityForResultOrder;
}
