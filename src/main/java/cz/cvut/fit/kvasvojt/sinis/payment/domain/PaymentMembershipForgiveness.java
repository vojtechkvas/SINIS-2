package cz.cvut.fit.kvasvojt.sinis.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.CreatedDeleted;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.EntityWithId;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "payment_membership_forgiveness")
public class PaymentMembershipForgiveness extends CreatedDeleted implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_payment_membership_forgiveness")
    private Long idPaymentMembershipForgiveness;

    @OneToOne(cascade = CascadeType.REMOVE)
    @JoinColumn(name = "id_membership", referencedColumnName = "id_membership", nullable = false)
    private Membership membership;


    public PaymentMembershipForgiveness() {
        super();
    }

    public PaymentMembershipForgiveness(Member createdBy,
                                        String createdComment,
                                        Membership membership
    ) {
        super(createdBy, createdComment);
        this.membership = membership;
    }

    public Long getId() {
        return idPaymentMembershipForgiveness;
    }
}
