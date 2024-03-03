package cz.cvut.fit.kvasvojt.sinis.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentMappingTypeEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class BankTransfer extends PaymentAbstract {


    public BankTransfer() {
        super();
    }


    @Column(name = "variable")
    private String variable = "";

    @Column(name = "specific")
    private String specific = "";

    @Column(name = "constant")
    private String constant;

    @Column(name = "bank_transaction_id")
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
        return specific.equalsIgnoreCase(PaymentMappingTypeEnum.MEMBERSHIP.getType());
    }

    @Override
    public boolean isMappedToPrinter() {
        return specific.equalsIgnoreCase(PaymentMappingTypeEnum.PRINTER.getType());
    }

    @Override
    public Long getPayerId() {
        return Long.valueOf(this.getVariable().trim());
    }
}
