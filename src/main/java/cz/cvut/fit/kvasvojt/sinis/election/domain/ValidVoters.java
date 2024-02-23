package cz.cvut.fit.kvasvojt.sinis.election.domain;

import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ValidVotersTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "valid_voters")
public class ValidVoters implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_valid_voters")
    private Long idValidVoters;

    @Column(name = "name", length = 256, nullable = false, unique = true)
    private ValidVotersTypeEnum name;

    @Column(name = "description", length = 256, nullable = false)
    private String description;

    @Column(name = "min_percentage", nullable = false)
    private Double minPercentage;

    public ValidVoters() {
        super();
    }

    public Long getId() {
        return idValidVoters;
    }
}
