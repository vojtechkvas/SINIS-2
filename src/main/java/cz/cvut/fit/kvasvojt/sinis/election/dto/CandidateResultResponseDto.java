package cz.cvut.fit.kvasvojt.sinis.election.dto;

import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberResponseDto;
import lombok.Data;

@Data
public class CandidateResultResponseDto {
    private MemberResponseDto member;
    private Integer onlineVoteCounter;
    private Integer offlineVoteCounter;
    private Boolean isElected;
    private Double percentage;
    private Integer priorityForResultOrder;
}
