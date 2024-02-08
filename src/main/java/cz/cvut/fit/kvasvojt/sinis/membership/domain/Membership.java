package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
@Table(name = "membership")
public class Membership implements EntityWithId {

    @Id
    @Column(name = "id_membership")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMembership;

    @ManyToOne
    @JoinColumn(name = "id_member")
    private Member member;

  //  @OneToOne
   // private PaymentMembershipForgiveness paymentMembershipForgiveness;

    @OneToOne(mappedBy = "membership")
    private PaymentMembershipForgiveness paymentMembershipForgiveness;


    @ManyToOne
    @JoinColumn(name = "id_membership_type")
    private MembershipType membershipType;

    @ManyToOne
    @JoinColumn(name = "id_semester")
    private Semester semester;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false)
    private Date createdAt;

    public Membership(
            Member member,
            MembershipType membershipType,
            Semester semester
    ) {
        this.member = member;
        this.membershipType = membershipType;
        this.semester = semester;
        this.createdAt = new Date();

    }

    public Membership() {
        this.createdAt = new Date();
    }

    @Override
    public Long getId() {
        return this.idMembership;
    }
}
