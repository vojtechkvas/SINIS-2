package cz.cvut.fit.kvasvojt.sinis.modules.election.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "candidate")
public class Candidate extends RecordableMember {

    @Id
    @Column(name = "id_candidate")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long idCandidate;

    @Column(name = "online_vote_counter", nullable = false)
    private Integer onlineVoteCounter = 0;


    @ManyToOne
    @JoinColumn(name = "id_election", referencedColumnName = "id_election", nullable = false)
    private Election election;

    public Candidate(Member createdBy,
                     String createdComment,
                     Member member
    ) {
        super(createdBy, createdComment, member);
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
