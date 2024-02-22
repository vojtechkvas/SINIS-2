package cz.cvut.fit.kvasvojt.sinis.election.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "election")
public class Election extends CreatedDeleted {

    @Id
    @Column(name = "id_election")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idElection;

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
