package cz.cvut.fit.kvasvojt.sinis.modules.network.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "switch")
public class Switch extends RecordableDeleteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_switch", length = 256)
    private Long idSwitch;

    @Column(name = "name", nullable = false)
    private String name;


    public Switch(
            String name
    ) {
        this.name = name;
    }

    public Switch() {
        super();
    }

    @Override
    public Long getId() {
        return idSwitch;
    }
}
