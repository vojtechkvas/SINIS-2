package cz.cvut.fit.kvasvojt.sinis.modules.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "payment", uniqueConstraints = {
        @UniqueConstraint(name = "unique_merchant_id", columnNames = {"merchant_id"}),
        @UniqueConstraint(name = "unique_order_id", columnNames = {"order_id"}),
        @UniqueConstraint(name = "unique_bank_transaction_id", columnNames = {"bank_transaction_id"})
})
public abstract class PaymentAbstract extends RecordableDeleteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_payment")
    private Long idPayment;

    @Column(name = "sum", nullable = false)
    private Integer sum;


    public PaymentAbstract() {
        super();
    }

    public PaymentAbstract(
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
