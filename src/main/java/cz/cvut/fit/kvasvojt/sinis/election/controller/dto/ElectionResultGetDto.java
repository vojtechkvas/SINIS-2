package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;


import lombok.Data;

@Data
public class ElectionResultGetDto  {

    private boolean electionFraudPresent;
    private Iterable<CandidateResultGetDto> candidates;
}
