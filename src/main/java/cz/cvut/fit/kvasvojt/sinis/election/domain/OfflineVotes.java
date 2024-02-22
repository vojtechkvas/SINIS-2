package cz.cvut.fit.kvasvojt.sinis.election.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "offline_votes")
public class OfflineVotes extends CreatedDeleted {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_offline_votes")
    private Long idOfflineVotes;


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
