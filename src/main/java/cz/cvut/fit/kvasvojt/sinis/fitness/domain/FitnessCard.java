package cz.cvut.fit.kvasvojt.sinis.fitness.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "fitness_card")
public class FitnessCard extends CreatedDeleted {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_fitness_card")
    private Long idFitnessCard;

    @ManyToOne
    @JoinColumn(name = "id_member")
    private Member member;

    @Column(name = "card_print", nullable = false)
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
        super(createdBy, createdComment);

        this.member = member;
        this.cardPrint = cardPrint;
    }

    @Override
    public Long getId() {
        return idFitnessCard;
    }

}
