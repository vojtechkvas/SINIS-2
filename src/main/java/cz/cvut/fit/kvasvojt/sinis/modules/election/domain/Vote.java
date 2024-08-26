package cz.cvut.fit.kvasvojt.sinis.modules.election.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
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
    @JoinColumn(name = "id_member", referencedColumnName = "id_member")
    private Member member;


    @Column(name = "is_online", nullable = false)
    private boolean isOnline;

    public Vote(
            Member createdBy,
            String createdComment
    ) {
        super(createdBy, createdComment);
    }

    public Vote() {

    }

    public void setIsOnline(boolean isOnline) {
        this.isOnline = isOnline;
    }


    @Override
    public Long getId() {
        return this.idVote;
    }
}
