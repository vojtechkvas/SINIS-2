package cz.cvut.fit.kvasvojt.sinis.printer.domain;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "print")
public class Print implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_print")
    private Long idPrint;

    @Column(name = "is_both_sides", nullable = false)
    private boolean isBothSides;

    @OneToMany(mappedBy = "print", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<ResourceUse> resourceUses;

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

    @Override
    public Long getId() {
        return idPrint;
    }

    public Print() {
        super();
    }
}
