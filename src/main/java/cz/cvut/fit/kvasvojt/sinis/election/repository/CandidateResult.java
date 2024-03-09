package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import lombok.Data;

@Data
public class CandidateResult  {

    private Member member;
    private String file;
    private Integer onlineVoteCounter;
    private Integer offlineVoteCounter;
    private Boolean isElected;
    private Double percentage;
    private Integer priorityForResultOrder;


    public CandidateResult(Member member,
                           String file,
                           Integer onlineVoteCounter,
                           Integer offlineVoteCounter,
                           Boolean isElected,
                           Double percentage,
                           Integer priorityForResultOrder
    ) {
        this.member = member;
        this.file = file;
        this.onlineVoteCounter = onlineVoteCounter;
        this.offlineVoteCounter = offlineVoteCounter;
        this.isElected = isElected;
        this.percentage = percentage;
        this.priorityForResultOrder = priorityForResultOrder;

    }

    public CandidateResult(Member member,
                           String file,
                           Integer onlineVoteCounter
    ) {
        this.member = member;
        this.file = file;
        this.onlineVoteCounter = onlineVoteCounter;

    }

    public CandidateResult(Member member
    ) {
        this.member = member;

    }


}
