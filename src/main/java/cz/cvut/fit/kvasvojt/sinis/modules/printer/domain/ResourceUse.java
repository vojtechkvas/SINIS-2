package cz.cvut.fit.kvasvojt.sinis.modules.printer.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "resource_use")
public class ResourceUse implements Identifiable {


    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_resource_use")
    private Long idResourceUse;

    @ManyToOne
    @JoinColumn(name = "id_print", nullable = false)
    private Print print;

    @ManyToOne
    @JoinColumn(name = "id_resource")
    private Resource resource;

    @Column(name = "amount", nullable = false)
    private double amount;

    public ResourceUse() {
        super();
    }

    public ResourceUse(
            Print print,
            Resource resource,
            double amount
    ) {
        this.print = print;
        this.resource = resource;
        this.amount = amount;
    }

    @Override
    public Long getId() {
        return idResourceUse;
    }
}
