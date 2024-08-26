package cz.cvut.fit.kvasvojt.sinis.modules.payment.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "semester")
public class Semester implements Identifiable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_semester")
    private Long idSemester;

    @Column(name = "year", nullable = false)
    private Integer year;

    @Column(name = "is_winter", nullable = false)
    private boolean isWinter;

    @Column(name = "start_of_semester", nullable = false)
    private LocalDateTime startOfSemester;

    @Column(name = "end_of_semester", nullable = false)
    private LocalDateTime endOfSemester;

    @Column(name = "start_of_mapping_payment", nullable = false)
    private LocalDateTime startOfMappingPayment;

    @Column(name = "end_of_mapping_payment", nullable = false)
    private LocalDateTime endOfMappingPayment;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "updated_by", referencedColumnName = "id_member")
    private Member updatedBy;

    public Semester() {
        this.updatedAt = LocalDateTime.now();
    }

    public Semester(
            Member updatedBy,
            Integer year,
            boolean isWinter,
            LocalDateTime startOfSemester,
            LocalDateTime endOfSemester,
            LocalDateTime startOfMappingPayment,
            LocalDateTime endOfMappingPayment
    ) {
        this.updatedAt = LocalDateTime.now();
        this.updatedBy = updatedBy;
        this.year = year;
        this.isWinter = isWinter;
        this.startOfSemester = startOfSemester;
        this.endOfSemester = endOfSemester;
        this.startOfMappingPayment = startOfMappingPayment;
        this.endOfMappingPayment = endOfMappingPayment;
    }

    @Override
    public Long getId() {
        return idSemester;
    }

    public void setUpdatedBy(Member updatedBy) {

        this.setUpdatedAt(LocalDateTime.now());
        this.updatedBy = updatedBy;
    }
}
