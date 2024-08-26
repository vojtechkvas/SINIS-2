package cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.enums.StuffTypeEnum;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "stuff", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"type"}),
        @UniqueConstraint(columnNames = {"description"})
})
public class Stuff implements Identifiable {

    @Id
    @Column(name = "id_stuff")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long idStuff;

    @Column(name = "type", nullable = false, length = 256)
    @Enumerated(EnumType.STRING)
    private StuffTypeEnum type;

    @Column(name = "description", length = 256)
    private String description;

    @Column(name = "max_quantity_for_one_member")
    private int maxQuantityForOneMember;

    public Stuff(StuffTypeEnum type, String description, int maxQuantityForOneMember) {
        this.type = type;
        this.description = description;
        this.maxQuantityForOneMember = maxQuantityForOneMember;
    }

    public Stuff() {

    }

    @Override
    public Long getId() {
        return this.idStuff;
    }
}
