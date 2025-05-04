package cz.cvut.fit.kvasvojt.sinis.modules.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "membership")
public class Membership extends RecordableEntity implements Identifiable {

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
    @JoinColumn(name = "id_payment_mapping")
    private PaymentMapping paymentMapping;

    @ManyToOne
    @JoinColumn(name = "id_membership_type", nullable = false)
    private MembershipType membershipType;

    @ManyToOne
    @JoinColumn(name = "id_semester", nullable = false)
    private Semester semester;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false, updatable = false)
    protected LocalDateTime createdAt;

    public Membership(
            Member member,
            MembershipType membershipType,
            Semester semester
    ) {
        this.member = member;
        this.membershipType = membershipType;
        this.semester = semester;
        this.createdAt = LocalDateTime.now();

    }

    public Membership() {
        this.createdAt = LocalDateTime.now();
    }

    @Override
    public Long getId() {
        return this.idMembership;
    }

}
