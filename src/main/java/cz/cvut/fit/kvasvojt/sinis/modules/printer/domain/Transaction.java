package cz.cvut.fit.kvasvojt.sinis.modules.printer.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentMapping;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;


@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@Table(name = "transaction")
public class Transaction extends RecordableMember {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_transaction")
    private Long idTransaction;

    @OneToOne
    @JoinColumn(name = "payment_mapping_id")
    private PaymentMapping paymentMapping;

    @OneToOne(mappedBy = "transaction")
    private Print print;

    @Column(name = "credit", nullable = false)
    private int credit;

    @Column(name = "bonus_credit", nullable = false)
    private int bonusCredit;

    public Transaction() {
        super();
    }

    public Transaction(
            Member createdBy,
            String createdComment,
            Member member,
            int credit,
            int bonusCredit
    ) {
        super(createdBy, createdComment, member);

        this.credit = credit;
        this.bonusCredit = bonusCredit;
    }

    @Override
    public Long getId() {
        return idTransaction;
    }

    public void setPaymentMapping(PaymentMapping paymentMapping) {
        this.print = null;
        this.paymentMapping = paymentMapping;
    }

    public void setPrintedPage(Print print) {
        this.paymentMapping = null;
        this.print = print;
    }
}