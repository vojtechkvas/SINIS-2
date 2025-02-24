package cz.cvut.fit.kvasvojt.sinis.modules.election.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.enums.ElectionTypeEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
@Entity
@Table(name = "election_type", uniqueConstraints = @UniqueConstraint(name = "unique_election_type", columnNames = "type"))
public class ElectionType implements Identifiable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_election_type")
    private Long idElectionType;

    @Column(name = "type", length = 256, nullable = false)
    private ElectionTypeEnum type;

    @Column(name = "description", length = 256, nullable = false)
    private String description;

    @Column(name = "min_percentage", nullable = false)
    private Double minPercentage;

    @Positive
    @Column(name = "max_votes_per_user", nullable = false)
    private int maxVotesPerUser = 1;

    public ElectionType(ElectionTypeEnum type, String description, Double minPercentage, int maxVotesPerUser) {
        this.type = type;
        this.description = description;
        this.minPercentage = minPercentage;
        this.maxVotesPerUser = maxVotesPerUser;
    }

    public ElectionType() {

    }

    public Long getId() {
        return idElectionType;
    }
}
