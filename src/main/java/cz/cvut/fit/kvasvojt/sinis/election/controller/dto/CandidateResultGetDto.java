package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import lombok.Data;

@Data
public class CandidateResultGetDto {
    private MemberGetDto member;
    private String file;
    private Integer onlineVoteCounter;
    private Integer offlineVoteCounter;
    private Boolean isElected;
    private Double percentage;
    private Integer priorityForResultOrder;
}
