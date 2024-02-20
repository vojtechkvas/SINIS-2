package cz.cvut.fit.kvasvojt.sinis.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentStatusEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "credit_card")
public class CreditCard extends Payment {


    public CreditCard() {
        super();
    }


    @Column(name = "pays_merchant_id")
    private String merchantId;

    @Column(name = "pays_order_id")
    private String orderId;

    @Column(name = "pays_status")
    private PaymentStatusEnum status;

    @Column(name = "pays_status_description")
    private String statusDescription;

    @Column(name = "pays_payment_start")
    private String paymentStart;


    public CreditCard(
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
        return true;
    }

    @Override
    public Long getPayerId() {
        return  Long.valueOf(this.getMerchantId().trim());
    }
}
