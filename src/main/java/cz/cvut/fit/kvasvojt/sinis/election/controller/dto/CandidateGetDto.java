package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedAndMemberPostDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CandidateGetDto extends CreatedAndMemberPostDto {

    private Long idCandidate;
    private String file;
    private Integer onlineVoteCounter;
}
