package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedAndMemberGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CandidateGetDto extends CreatedDeletedAndMemberGetDto {

    private Long idCandidate;
    private String file;
    private Integer onlineVoteCounter;
}
