package cz.cvut.fit.kvasvojt.sinis.modules.election.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;


@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "offline_votes")
public class OfflineVotes extends RecordableDeleteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_offline_votes")
    private Long idOfflineVotes;

    @ManyToOne
    @JoinColumn(name = "id_candidate", referencedColumnName = "id_candidate", nullable = false)
    private Candidate candidate;

    @Column(name = "vote_counter", nullable = false)
    private Integer voteCounter;

    @Column(name = "priority_for_result_order", nullable = false)
    private Integer priorityForResultOrder;


    public OfflineVotes() {
        super();
    }


    public OfflineVotes(Member createdBy, String createdComment) {
        super(createdBy, createdComment);

    }

    @Override
    public Long getId() {
        return idOfflineVotes;
    }
}
