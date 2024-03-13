package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedAndMemberPostDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.File;

@EqualsAndHashCode(callSuper = true)
@Data
public class CandidateGetDto extends CreatedAndMemberPostDto {

    private Long idCandidate;
    private File file;
    private Integer onlineVoteCounter;
}
