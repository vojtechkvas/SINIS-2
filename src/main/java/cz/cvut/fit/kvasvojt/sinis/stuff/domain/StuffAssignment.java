package cz.cvut.fit.kvasvojt.sinis.stuff.domain;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.CreatedDeletedAndMember;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "stuff_assignment")
public class StuffAssignment extends CreatedDeletedAndMember {

    @Id
    @Column(name = "id_stuff_assignment")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long idStuffAssignment;

    @ManyToOne
    @JoinColumn(name = "id_stuff")
    private Stuff stuff;


    public StuffAssignment(
            Member createdBy,
            String createdComment,
            Member member,
            Stuff stuff
    ) {
        super(createdBy, createdComment, member);
        this.stuff = stuff;
    }

    public StuffAssignment() {
        super();
    }

    @Override
    public Long getId() {
        return this.idStuffAssignment;
    }
}
