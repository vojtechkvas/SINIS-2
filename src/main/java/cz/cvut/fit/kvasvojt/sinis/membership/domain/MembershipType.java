package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.MembershipTypeEnum;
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


    public MembershipType(MembershipTypeEnum membershipType, String description) {
        this.membershipType = membershipType;
        this.description = description;
    }

    public MembershipType() {

    }

    @Override
    public Long getId() {
        return this.idMembershipType;
    }
}
