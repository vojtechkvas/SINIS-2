package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;


@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "associate_faculty")
public class AssociateFaculty extends CreatedDeleted {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_associate_faculty")
    private Long idAssociateFaculty;

    @ManyToOne
    @JoinColumn(name = "id_member", nullable = false)
    private Member member;

    @ManyToOne
    @JoinColumn(name = "id_faculty", nullable = false)
    private Faculty faculty;

    public AssociateFaculty() {
        super();
    }


    @Override
    public Long getId() {
        return idAssociateFaculty;
    }

    public AssociateFaculty(Member createdBy, String createdComment, Member idMember, Faculty idFaculty) {
        super(createdBy, createdComment);
        this.member = idMember;
        this.faculty = idFaculty;

    }
/*
    public AssociateFaculty() {
        super();
    }
*/
}
