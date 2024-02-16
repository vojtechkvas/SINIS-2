package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
@Table(name = "role_assignment")
public class RoleAssignment extends CreatedDeleted {

    @Id
    @Column(name = "id_role_assignment")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRoleAssignment;

    @JsonIgnore
    @ToString.Exclude
    @ManyToOne
    @JoinColumn(name = "id_member")
    private Member member;

    @ManyToOne
    @JoinColumn(name = "id_role")
    private Role role;


    public RoleAssignment(
                          Member createdBy,
                          String createdComment,
                          Role role,
                          Member member
    ) {
        super(createdBy, createdComment);

        this.member = member;
        this.role = role;
    }

    public RoleAssignment() {
        super();
    }

    @Override
    public Long getId() {
        return this.idRoleAssignment;
    }
}
