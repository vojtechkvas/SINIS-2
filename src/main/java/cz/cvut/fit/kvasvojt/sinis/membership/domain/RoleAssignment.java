package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeletedAndMember;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "role_assignment")
public class RoleAssignment extends CreatedDeletedAndMember {

    @Id
    @Column(name = "id_role_assignment")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long idRoleAssignment;

    @ManyToOne
    @JoinColumn(name = "id_role")
    private Role role;

    public RoleAssignment() {
        super();
    }

    @Override
    public Long getId() {
        return this.idRoleAssignment;
    }
}
