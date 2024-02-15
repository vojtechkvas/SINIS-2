package cz.cvut.fit.kvasvojt.sinis.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "payment_membership_forgiveness")
public class PaymentMembershipForgiveness extends CreatedDeleted implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_payment_membership_forgiveness")
    private Long idPaymentMembershipForgiveness;


    //   @OneToOne(mappedBy = "paymentMembershipForgiveness", cascade = CascadeType.REMOVE)
    //   private Membership membership;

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
