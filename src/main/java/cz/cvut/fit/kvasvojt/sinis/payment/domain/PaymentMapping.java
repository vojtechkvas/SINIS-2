package cz.cvut.fit.kvasvojt.sinis.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "payment_mapping")
public class PaymentMapping extends CreatedDeleted {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_payment_mapping")
    private Long idPaymentMapping;

    @ManyToOne
    @JoinColumn(name = "id_payment", referencedColumnName = "id_payment", nullable = false)
    private Payment idPayment;

    @Column(name = "is_automatic", nullable = false)
    private Boolean automatic;

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "paymentMapping", cascade = CascadeType.REMOVE)
    private List<Membership> memberships;

    //  @Column(name = "type", nullable = false)
    //   private String type;

    public PaymentMapping() {
        super();
    }

    public Long getId() {
        return idPaymentMapping;
    }


    public PaymentMapping(
            Member createdBy,
            String createdComment,
            Payment idPayment,
            Boolean automatic
    ) {
        super(createdBy, createdComment);

        this.idPayment = idPayment;
        this.automatic = automatic;
    }
}
