package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;


import lombok.Data;

@Data
public class ElectionResultResponseDto  {

    private boolean electionFraudPresent;
    private Iterable<CandidateResultResponseDto> candidates;
}
