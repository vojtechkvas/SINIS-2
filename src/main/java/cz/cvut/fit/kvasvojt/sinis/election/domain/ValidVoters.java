package cz.cvut.fit.kvasvojt.sinis.election.domain;

import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ValidVotersTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "valid_voters")
public class ValidVoters  implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_valid_voters")
    private Long idValidVoters;

    @Column(name = "type", nullable = false, length = 256)
    @Enumerated(EnumType.STRING)
    private ValidVotersTypeEnum type;

    @Column(unique = true)
    private String description;

    public ValidVoters() {
        super();
    }

    public Long getId() {
        return idValidVoters;
    }
}
