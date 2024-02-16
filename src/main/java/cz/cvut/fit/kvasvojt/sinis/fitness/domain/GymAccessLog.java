package cz.cvut.fit.kvasvojt.sinis.fitness.domain;

import cz.cvut.fit.kvasvojt.sinis.fitness.domain.enums.FitnessReaderEnum;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.Created;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "gym_access_log")
public class GymAccessLog extends Created {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_gym_access_log")
    private Long idGymAccessLog;

    @ManyToOne
    @JoinColumn(name = "id_fitness_card", nullable = false)
    private FitnessCard fitnessCard;

    @Column(name = "card_print", nullable = false)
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
