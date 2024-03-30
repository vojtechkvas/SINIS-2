package cz.cvut.fit.kvasvojt.sinis.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedDeletedAndMemberResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CandidateResponseDto extends CreatedDeletedAndMemberResponseDto {

    private Long idCandidate;
    private Integer onlineVoteCounter;
}
