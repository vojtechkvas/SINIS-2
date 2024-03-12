package cz.cvut.fit.kvasvojt.sinis.election.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;


@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "offline_votes")
public class OfflineVotes extends CreatedDeleted {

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


    @Override
    public Long getId() {
        return idOfflineVotes;
    }

    public OfflineVotes(Member createdBy, String createdComment) {
        super(createdBy, createdComment);

    }
}
