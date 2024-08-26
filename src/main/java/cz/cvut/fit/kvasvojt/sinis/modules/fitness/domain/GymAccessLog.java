package cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.enums.FitnessReaderEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "gym_access_log")
public class GymAccessLog extends RecordableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_gym_access_log")
    private Long idGymAccessLog;

    @ManyToOne
    @JoinColumn(name = "id_fitness_card", nullable = false)
    private FitnessCard fitnessCard;

    @Column(name = "reader", nullable = false)
    private FitnessReaderEnum reader;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "entry_at", nullable = false)
    private LocalDateTime entryAt;

    @Column(name = "entry", nullable = false)
    private boolean isEntry;


    public GymAccessLog() {
        super();
    }

    public GymAccessLog(
            Member createdBy,
            String createdComment,
            FitnessCard fitnessCard,
            FitnessReaderEnum reader,
            LocalDateTime entryAt,
            boolean isEntry
    ) {
        super(createdBy, createdComment);

        this.fitnessCard = fitnessCard;
        this.reader = reader;
        this.entryAt = entryAt;
        this.isEntry = isEntry;
    }

    @Override
    public Long getId() {
        return idGymAccessLog;
    }

}
