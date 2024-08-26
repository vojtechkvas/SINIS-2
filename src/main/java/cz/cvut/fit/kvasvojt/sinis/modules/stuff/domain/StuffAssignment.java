package cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "stuff_assignment")
public class StuffAssignment extends RecordableMember {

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
