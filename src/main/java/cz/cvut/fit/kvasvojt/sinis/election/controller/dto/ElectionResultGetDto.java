package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;


import lombok.Data;

import java.util.List;

@Data
public class ElectionResultGetDto  {

    private boolean electionFraud;
    private Iterable<CandidateResultGetDto> candidates;
}
