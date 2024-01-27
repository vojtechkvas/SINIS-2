package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.Date;

@Data
@Entity
@Table(name = "role_assignment")
public class RoleAssignment implements EntityWithId {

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

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false)
    private Date createdAt;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "created_by", referencedColumnName = "id_member", nullable = false)
    private Member createdBy;

    @Column(name = "created_comment", nullable = false, length = 256)
    private String createdComment;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "deleted_at", nullable = true)
    private Date deletedAt;

    @ManyToOne
    @JoinColumn(name = "deleted_by", referencedColumnName = "id_member", nullable = true)
    private Member deletedBy;

    @Column(name = "deleted_comment", nullable = true, length = 256)
    private String deletedComment;

    public RoleAssignment(Member member,
                          String createdComment,
                          Role role,
                          Member createdBy
                          ) {

        this.member = member;
        this.createdComment = createdComment;
        this.role = role;
        this.createdBy = createdBy;

        //  Member createdBy;
        this.createdAt = new Date();
    }

    public RoleAssignment() {
        this.createdAt = new Date();
    }

    @Override
    public Long getId() {
        return this.idRoleAssignment;
    }
}
