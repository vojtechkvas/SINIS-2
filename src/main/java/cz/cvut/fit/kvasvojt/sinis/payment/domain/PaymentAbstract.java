package cz.cvut.fit.kvasvojt.sinis.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "payment")
public abstract class PaymentAbstract extends CreatedDeleted {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_payment")
    private Long idPayment;

    @Column(name = "sum", nullable = false)
    private Integer sum;

    @Column(name = "note", nullable = false)
    private String note;

    public PaymentAbstract() {
        super();
    }

    public Long getId() {
        return idPayment;
    }


    public PaymentAbstract(
            Member createdBy,
            String createdComment,
            int sum,
            String note
    ) {
        super(createdBy, createdComment);

        this.sum = sum;
        this.note = note;
    }

    public abstract boolean isMappedToMembership();

    public abstract boolean isMappedToPrinter();
    public abstract Long getPayerId();
}
