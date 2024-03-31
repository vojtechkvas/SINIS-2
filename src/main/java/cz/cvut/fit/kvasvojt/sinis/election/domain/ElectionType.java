package cz.cvut.fit.kvasvojt.sinis.election.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.EntityWithId;
import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ElectionTypeEnum;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "election_type")
public class ElectionType implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_election_type")
    private Long idElectionType;

    @Column(name = "name", length = 256, nullable = false, unique = true)
    private ElectionTypeEnum type;

    @Column(name = "description", length = 256, nullable = false)
    private String description;

    @Column(name = "min_percentage", nullable = false)
    private Double minPercentage;

    public ElectionType(ElectionTypeEnum type, String description, Double minPercentage) {
        this.type = type;
        this.description = description;
        this.minPercentage = minPercentage;
    }

    public ElectionType() {

    }

    public Long getId() {
        return idElectionType;
    }
}
