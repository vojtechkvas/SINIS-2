package cz.cvut.fit.kvasvojt.sinis.election.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.Created;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "vote")
public class Vote extends Created {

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
