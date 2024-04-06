package cz.cvut.fit.kvasvojt.sinis.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityAndMemberResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CandidateResponseDto extends RecordableDeleteEntityAndMemberResponseDto {

    private Long idCandidate;
    private Integer onlineVoteCounter;
}
