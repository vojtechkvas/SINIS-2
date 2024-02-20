package cz.cvut.fit.kvasvojt.sinis.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "bank_transfer")
public class BankTransfer extends Payment {


    public BankTransfer() {
        super();
    }


    @Column(name = "variable")
    private String variable;

    @Column(name = "specific")
    private String specific;

    @Column(name = "constant")
    private String constant;

    @Column(name = "bank_transaction_id", unique = true)
    private String bankTransactionId;

    @Column(name = "transaction_info_json")
    private String transactionInfoJson;


    public BankTransfer(
            Member createdBy,
            String createdComment,
            int sum,
            String note
    ) {
        super(createdBy, createdComment, sum, note);
    }

    @Override
    public boolean isMappedToMembership() {
        return false;
    }

    @Override
    public boolean isMappedToPrinter() {
        return true ;
    }

    @Override
    public Long getPayerId() {
        return Long.valueOf(this.getVariable().trim());
    }
}
