package cz.cvut.fit.kvasvojt.sinis.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentMappingTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentStatusEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class CreditCard extends PaymentAbstract {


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
    private LocalDateTime paymentStart;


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
        return getTypeOfMapping().equalsIgnoreCase(PaymentMappingTypeEnum.MEMBERSHIP.getType());
    }

    @Override
    public boolean isMappedToPrinter() {
        return getTypeOfMapping().equalsIgnoreCase(PaymentMappingTypeEnum.PRINTER.getType());
    }


    @Override
    public Long getPayerId() {
        return Long.valueOf(this.getMemberId().trim());
    }

    public String getTypeOfMapping() {
        String[] parts = merchantId.split("-");
        if (parts.length != 2) {
            return "";
        }
        return parts[0];
    }

    public String getMemberId() {
        String[] parts = merchantId.split("-");
        if (parts.length != 2) {
            return "";
        }
        return parts[1];
    }
}
