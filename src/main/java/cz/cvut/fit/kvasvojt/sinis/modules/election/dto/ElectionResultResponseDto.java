package cz.cvut.fit.kvasvojt.sinis.modules.election.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Collection;

@Data
public class ElectionResultResponseDto {

    @Schema(example = "false")
    private boolean electionFraudPresent;

    private Collection<CandidateResultResponseDto> candidates;
}
