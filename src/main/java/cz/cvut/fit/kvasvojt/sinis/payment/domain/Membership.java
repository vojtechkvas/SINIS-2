package cz.cvut.fit.kvasvojt.sinis.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "membership")
public class Membership implements EntityWithId {

    @Id
    @Column(name = "id_membership")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long idMembership;

    @ManyToOne
    @JoinColumn(name = "id_member")
    private Member member;

    @OneToOne(mappedBy = "membership")
    private PaymentMembershipForgiveness paymentMembershipForgiveness;

    @ManyToOne
    @JoinColumn(name = "payment_mapping_id")
    private PaymentMapping paymentMapping;

    @ManyToOne
    @JoinColumn(name = "id_membership_type", nullable = false)
    private MembershipType membershipType;

    @ManyToOne
    @JoinColumn(name = "id_semester", nullable = false)
    private Semester semester;

    public Membership(
            Member member,
            MembershipType membershipType,
            Semester semester
    ) {
        this.member = member;
        this.membershipType = membershipType;
        this.semester = semester;

    }

    public Membership() {
    }

    @Override
    public Long getId() {
        return this.idMembership;
    }

/*
    @PrePersist
    public void enforceCreationConstraint() {
        if (!((paymentMapping == null && paymentMembershipForgiveness != null) ||
                (paymentMapping != null && paymentMembershipForgiveness == null))) {
            throw new IllegalStateException("Membership has to be link to paymentMapping or paymentMembershipForgiveness but not both at the same time.");
        }
    }
    */

}
