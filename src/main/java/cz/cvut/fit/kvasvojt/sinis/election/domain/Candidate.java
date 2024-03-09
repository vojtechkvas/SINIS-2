package cz.cvut.fit.kvasvojt.sinis.election.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "candidate")
public class Candidate extends CreatedDeleted {

    @Id
    @Column(name = "id_candidate")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCandidate;

    @Column(name = "file", length = 256, nullable = false, unique = true)
    private String file;

    @Column(name = "online_vote_counter", nullable = false)
    private Integer onlineVoteCounter = 0;

    @ManyToOne
    @JoinColumn(name = "id_member", nullable = false)
    private Member member;

    @ManyToOne
    @JoinColumn(name = "id_election", referencedColumnName = "id_election", nullable = false)
    private Election election;

    public Candidate(Member createdBy,
                     String createdComment,
                     Member member
    ) {
        super(createdBy, createdComment);
        this.member = member;
    }

    public Candidate() {

    }


    @Override
    public Long getId() {
        return this.idCandidate;
    }

    public void addVote() {
        this.onlineVoteCounter++;
    }
}
