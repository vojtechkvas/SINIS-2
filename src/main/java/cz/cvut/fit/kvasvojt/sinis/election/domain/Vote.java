package cz.cvut.fit.kvasvojt.sinis.election.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableEntity;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "vote")
public class Vote extends RecordableEntity {

    @Id
    @Column(name = "id_vote")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long idVote;

    @ManyToOne
    @JoinColumn(name = "id_election", referencedColumnName = "id_election", nullable = false)
    private Election election;

    @ManyToOne
    @JoinColumn(name = "id_member", referencedColumnName = "id_member", nullable = false)
    private Member member;


    @Column(name = "is_online", nullable = false)
    private Boolean isOnline;

    public Vote(
            Member createdBy,
            String createdComment
    ) {
        super(createdBy, createdComment);
    }

    public Vote() {

    }

    @Override
    public Long getId() {
        return this.idVote;
    }
}
