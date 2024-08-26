package cz.cvut.fit.kvasvojt.sinis.modules.printer.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.enums.PrinterResourceEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "resource")
public class Resource extends RecordableDeleteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_resource")
    private Long idResource;

    @Column(name = "type", nullable = false, length = 256)
    private PrinterResourceEnum type;

    @Column(name = "price", nullable = false)
    private double price;

    @Column(name = "price_begin", nullable = false)
    private LocalDateTime priceBegin;

    @Column(name = "price_end", nullable = false)
    private LocalDateTime priceEnd;

    public Resource() {
        super();
    }

    public Resource(
            Member createdBy,
            String createdComment,
            PrinterResourceEnum type,
            double price,
            LocalDateTime priceBegin,
            LocalDateTime priceEnd

    ) {
        super(createdBy, createdComment);

        this.type = type;
        this.price = price;
        this.priceBegin = priceBegin;
        this.priceEnd = priceEnd;
    }

    @Override
    public Long getId() {
        return idResource;
    }
}
