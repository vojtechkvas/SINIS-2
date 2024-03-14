package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedAndMemberResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CandidateResponseDto extends CreatedDeletedAndMemberResponseDto {

    private Long idCandidate;
    private Integer onlineVoteCounter;
}
