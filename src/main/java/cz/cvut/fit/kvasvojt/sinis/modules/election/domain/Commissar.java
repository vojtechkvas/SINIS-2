package cz.cvut.fit.kvasvojt.sinis.modules.election.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "commissar")
public class Commissar extends RecordableMember {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_commissar")
    private Long idCommissar;

    @ManyToOne
    @JoinColumn(name = "id_election", referencedColumnName = "id_election", nullable = false)
    private Election election;

    public Commissar() {
        super();
    }

    @Override
    public Long getId() {
        return idCommissar;
    }

}
