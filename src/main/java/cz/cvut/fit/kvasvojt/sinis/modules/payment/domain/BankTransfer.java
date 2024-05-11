package cz.cvut.fit.kvasvojt.sinis.modules.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class BankTransfer extends PaymentAbstract {

    @Column(name = "variable")
    private Long variable;

    @Column(name = "specific")
    private int specific;

    @Column(name = "constant")
    private int constant;

    @Column(name = "bank_transaction_id", length = 256)
    private String bankTransactionId;

    @Column(name = "transaction_info_json", length = 256)
    private String transactionInfoJson;

    @Column(name = "note", length = 256)
    private String note;


    public BankTransfer() {
        super();
    }


    public BankTransfer(
            Member createdBy,
            String createdComment,
            int sum
    ) {
        super(createdBy, createdComment, sum);
    }

    @Override
    public boolean isMappedToMembership() {
        return specific == 1;
    }

    @Override
    public boolean isMappedToPrinter() {
        return specific == 2;
    }

    @Override
    public boolean isReadyToBeMapped() {
        return true;
    }

    @Override
    public Long getPayerId() {
        return variable;
    }

    @PrePersist
    public void enforceNotNullConstraint() {

        if (bankTransactionId == null) {
            throw new IllegalStateException("In bankTransfer bankTransactionId cannot be null.");
        }
    }
}
