package cz.cvut.fit.kvasvojt.sinis.modules.election.repository;

import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import lombok.Data;

@Data
public class CandidateResult {

    private Member member;
    private Integer onlineVoteCounter;
    private Integer offlineVoteCounter;
    private boolean isElected;
    private Double percentage;
    private Integer priorityForResultOrder;


    public CandidateResult(Member member,
                           Integer onlineVoteCounter,
                           Integer offlineVoteCounter,
                           boolean isElected,
                           Double percentage,
                           Integer priorityForResultOrder
    ) {
        this.member = member;
        this.onlineVoteCounter = onlineVoteCounter;
        this.offlineVoteCounter = offlineVoteCounter;
        this.isElected = isElected;
        this.percentage = percentage;
        this.priorityForResultOrder = priorityForResultOrder;

    }

    public CandidateResult(Member member,
                           Integer onlineVoteCounter
    ) {
        this.member = member;
        this.onlineVoteCounter = onlineVoteCounter;

    }

    public CandidateResult(Member member
    ) {
        this.member = member;
    }


}
