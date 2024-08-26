package cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "fitness_card")
public class FitnessCard extends RecordableMember {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_fitness_card")
    private Long idFitnessCard;


    @Column(name = "card_print", nullable = false, length = 256)
    private String cardPrint;

    public FitnessCard() {
        super();
    }

    public FitnessCard(
            Member createdBy,
            String createdComment,
            Member member,
            String cardPrint
    ) {
        super(createdBy, createdComment, member);
        this.cardPrint = cardPrint;
    }

    @Override
    public Long getId() {
        return idFitnessCard;
    }

}
