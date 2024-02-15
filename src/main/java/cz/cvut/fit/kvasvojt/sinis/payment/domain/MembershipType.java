package cz.cvut.fit.kvasvojt.sinis.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "membership_type")
public class MembershipType implements EntityWithId {

    @Id
    @Column(name = "id_membership_type")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMembershipType;

    @Column(name = "type", unique = true, nullable = false, length = 256)
    @Enumerated(EnumType.STRING)
    private MembershipTypeEnum membershipType;

    @Column(unique = true, nullable = false)
    private String description;

    @Column(unique = false, nullable = false)
    private Integer price;


    public MembershipType(MembershipTypeEnum membershipType, String description, Integer price) {
        this.membershipType = membershipType;
        this.description = description;
        this.price = price;
    }

    public MembershipType() {

    }

    @Override
    public Long getId() {
        return this.idMembershipType;
    }
}
