package cz.cvut.fit.kvasvojt.sinis.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentMappingTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentStatusEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class CreditCard extends PaymentAbstract {


    @Column(name = "merchant_id", length = 256)// , unique = true
    private String merchantId;

    @Column(name = "order_id", length = 256) // , unique = true
    private String orderId;

    @Column(name = "status", length = 256)
    private PaymentStatusEnum status;

    @Column(name = "status_description", length = 256)
    private String statusDescription;

    @Column(name = "payment_start")
    private LocalDateTime paymentStart;

    @Column(name = "mapped_to")
    private PaymentMappingTypeEnum mappedTo;

    @Column(name = "id_member")
    private Long idMember;


    @Column(name = "updated_status_at")
    private LocalDateTime updatedStatusAt;


    public CreditCard() {
        super();
    }


    public CreditCard(
            Member createdBy,
            String createdComment,
            int sum
    ) {
        super(createdBy, createdComment, sum);

    }

    @Override
    public boolean isMappedToMembership() {
        return mappedTo == PaymentMappingTypeEnum.MEMBERSHIP;
    }

    @Override
    public boolean isMappedToPrinter() {
        return mappedTo == PaymentMappingTypeEnum.PRINTER;
    }

    @Override
    public boolean isReadyToBeMapped() {
        return PaymentStatusEnum.PAID == status;
    }


    @Override
    public Long getPayerId() {
        return idMember;
    }

    @PrePersist
    public void enforceNotNullConstraint() {

        if (
                merchantId == null
        ) {
            throw new IllegalStateException("In creditCard merchantId cannot be null.");
        }
        if (
                orderId == null
        ) {
            throw new IllegalStateException("In creditCard orderId cannot be null.");
        }
        if (
                status == null
        ) {
            throw new IllegalStateException("In creditCard status cannot be null.");
        }
    }
}
