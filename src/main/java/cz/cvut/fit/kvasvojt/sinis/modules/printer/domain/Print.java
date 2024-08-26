package cz.cvut.fit.kvasvojt.sinis.modules.printer.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Collection;

@Data
@Entity
@Table(name = "print")
public class Print implements Identifiable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_print")
    private Long idPrint;

    @Column(name = "is_both_sides", nullable = false)
    private boolean isBothSides;

    @OneToMany(mappedBy = "print", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Collection<ResourceUse> resourceUses;

    @OneToOne
    @JoinColumn(name = "transaction_id", nullable = false)
    private Transaction transaction;

    public Print(
            boolean isBothSides,
            Transaction transaction
    ) {
        this.isBothSides = isBothSides;
        this.transaction = transaction;
    }

    public Print() {
        super();
    }

    @Override
    public Long getId() {
        return idPrint;
    }
}
