package cz.cvut.fit.kvasvojt.sinis.modules.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "payment")
public abstract class PaymentAbstract extends RecordableDeleteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_payment")
    private Long idPayment;

    @Column(name = "sum", nullable = false)
    private Integer sum;


    protected PaymentAbstract() {
        super();
    }

    protected PaymentAbstract(
            Member createdBy,
            String createdComment,
            int sum
    ) {
        super(createdBy, createdComment);

        this.sum = sum;
    }

    public Long getId() {
        return idPayment;
    }

    public abstract boolean isMappedToMembership();

    public abstract boolean isMappedToPrinter();

    public abstract boolean isReadyToBeMapped();

    public abstract Long getPayerId();


}
