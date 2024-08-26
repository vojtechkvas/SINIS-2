package cz.cvut.fit.kvasvojt.sinis.modules.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Transaction;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Collection;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "payment_mapping")
public class PaymentMapping extends RecordableDeleteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_payment_mapping")
    private Long idPaymentMapping;

    @ManyToOne
    @JoinColumn(name = "id_payment", referencedColumnName = "id_payment", nullable = false)
    private PaymentAbstract payment;

    @Column(name = "is_automatic", nullable = false)
    private boolean automatic;

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "paymentMapping", cascade = CascadeType.REMOVE)
    private Collection<Membership> memberships;

    @OneToOne(mappedBy = "paymentMapping")
    private Transaction transaction;

    public PaymentMapping() {
        super();
    }

    public PaymentMapping(
            Member createdBy,
            String createdComment,
            PaymentAbstract payment,
            boolean automatic
    ) {
        super(createdBy, createdComment);

        this.payment = payment;
        this.automatic = automatic;
    }

    public Long getId() {
        return idPaymentMapping;
    }
}
