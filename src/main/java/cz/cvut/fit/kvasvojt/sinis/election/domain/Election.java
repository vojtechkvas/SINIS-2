package cz.cvut.fit.kvasvojt.sinis.election.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "election")
public class Election extends CreatedDeleted {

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

    @Column(name = "candidate_publish", nullable = false)
    private LocalDateTime candidatePublish;

    @Column(name = "election_start", nullable = false)
    private LocalDateTime electionStart;

    @Column(name = "election_stop", nullable = false)
    private LocalDateTime electionStop;

    @Column(name = "result_publish", nullable = false)
    private LocalDateTime resultPublish;

    @Column(name = "voters_count", nullable = false)
    private Integer votersCount;

    @ManyToOne
    @JoinColumn(name = "id_election_type", referencedColumnName = "id_election_type")
    private ElectionType electionType;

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
