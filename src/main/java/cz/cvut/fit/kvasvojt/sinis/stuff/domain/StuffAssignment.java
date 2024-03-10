package cz.cvut.fit.kvasvojt.sinis.stuff.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "stuff_assignment")
public class StuffAssignment extends CreatedDeleted {

    @Id
    @Column(name = "id_stuff_assignment")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long idStuffAssignment;

    @ManyToOne
    @JoinColumn(name = "id_member")
    private Member member;

    @ManyToOne
    @JoinColumn(name = "id_stuff")
    private Stuff stuff;


    public StuffAssignment(

            Member createdBy,
            String createdComment,
            Member member,
            Stuff stuff
    ) {
        super(createdBy, createdComment);

        this.member = member;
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
