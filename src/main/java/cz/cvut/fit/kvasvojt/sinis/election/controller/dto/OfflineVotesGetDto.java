package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;

@Data
public class OfflineVotesGetDto extends CreatedDeletedGetDto {

    private Long idOfflineVotes;
    private CandidateGetDto candidate;
    private Integer voteCounter;
    private Integer priorityForResultOrder;
}
