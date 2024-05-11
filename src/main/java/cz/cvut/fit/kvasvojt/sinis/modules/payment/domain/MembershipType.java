package cz.cvut.fit.kvasvojt.sinis.modules.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.Identifiable;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "membership_type", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"membershipType"}),
        @UniqueConstraint(columnNames = {"description"})
})
public class MembershipType implements Identifiable {

    @Id
    @Column(name = "id_membership_type")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long idMembershipType;

    @Column(name = "type", nullable = false, length = 256)
    @Enumerated(EnumType.STRING)
    private MembershipTypeEnum membershipType;

    @Column(name = "description", nullable = false, length = 256)
    private String description;

    @Column(name = "price", nullable = false)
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
