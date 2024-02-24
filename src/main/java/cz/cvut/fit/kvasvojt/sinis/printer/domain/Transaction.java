package cz.cvut.fit.kvasvojt.sinis.printer.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;


@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@Table(name = "transaction")
public class Transaction extends CreatedDeleted {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_transaction")
    private Long idTransaction;

    @ManyToOne
    @JoinColumn(name = "id_member", nullable = false)
    private Member member;

    @OneToOne
    @JoinColumn(name = "payment_mapping_id", unique = true)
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
        super(createdBy, createdComment);

        this.member = member;
        this.credit = credit;
        this.bonusCredit = bonusCredit;
    }

    @Override
    public Long getId() {
        return idTransaction;
    }

    public void setPaymentMapping(PaymentMapping paymentMapping) {
        System.out.println("setPaymentMapping");
        this.print = null;
        this.paymentMapping = paymentMapping;
    }

    public void setPrintedPage(Print print) {
        System.out.println("setPrintedPage");
        this.paymentMapping = null;
        this.print = print;
    }
}