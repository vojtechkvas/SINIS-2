package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "role", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"type"}),
        @UniqueConstraint(columnNames = {"description"})
})
public class Role implements EntityWithId{

    @Id
    @Column(name = "id_role")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRole;

    @Column(unique = true)
    private String type;

    @Column(unique = true)
    private String description;

 /*
   @OneToMany(fetch = FetchType.EAGER, mappedBy = "role")
    private List<RoleAssignment> roleAssignments;
*/

    public Role(String type, String description) {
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
