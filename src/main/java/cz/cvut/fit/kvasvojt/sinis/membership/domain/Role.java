package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "role", uniqueConstraints = {
        @UniqueConstraint(name = "role_type",columnNames = {"type"}),
        @UniqueConstraint(name = "role_description",columnNames = {"description"})
})
public class Role implements EntityWithId {

    @Id
    @Column(name = "id_role")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long idRole;

    @Column(name = "type", nullable = false, length = 256)
    @Enumerated(EnumType.STRING)
    private RoleTypeEnum type;

    @Column(unique = true)
    private String description;

    public Role(RoleTypeEnum type, String description) {
        this.type = type;
        this.description = description;
    }

    public Role() {

    }

    @Override
    public Long getId() {
        return this.idRole;
    }
}
