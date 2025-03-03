package cz.cvut.fit.kvasvojt.sinis.modules.election.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "election")
public class Election extends RecordableDeleteEntity {

    @Id
    @Column(name = "id_election")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long idElection;

    @Column(name = "description", length = 256, nullable = false)
    private String description;

    @Column(name = "candidate_start", nullable = false)
    private LocalDateTime candidateStart;

    @Column(name = "candidate_stop", nullable = false)
    private LocalDateTime candidateStop;

    @Column(name = "election_start", nullable = false)
    private LocalDateTime electionStart;

    @Column(name = "election_stop", nullable = false)
    private LocalDateTime electionStop;

    @Column(name = "result_publish", nullable = false)
    private LocalDateTime resultPublish;

    @Column(name = "voters_count", nullable = false)
    private Integer votersCount;

    @Positive
    @Column(name = "max_votes_per_user", nullable = false)
    private int maxVotesPerUser = 1;

    @ManyToOne
    @JoinColumn(name = "id_election_type", referencedColumnName = "id_election_type", nullable = false)
    private ElectionType electionType;


    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL, orphanRemoval = true)
    private Collection<Candidate> candidates;

    public Election(
            Member createdBy,
            String createdComment
    ) {
        super(createdBy, createdComment);

    }

    public Election() {
        super();
    }

    @Override
    public Long getId() {
        return this.idElection;
    }
}
