package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "semester")
public class Semester implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_semester")
    private Long idSemester;

    @Column(name = "year", nullable = false)
    private Integer year;

    @Column(name = "is_winter", nullable = false)
    private Boolean isWinter;

    @Column(name = "start_of_semester", nullable = false)
    private Date startOfSemester;

    @Column(name = "end_of_semester", nullable = false)
    private Date endOfSemester;

    @Column(name = "start_of_mapping_payment", nullable = false)
    private Date startOfMappingPayment;

    @Column(name = "end_of_mapping_payment", nullable = false)
    private Date endOfMappingPayment;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at", nullable = false)
    private Date updatedAt;

    @ManyToOne
    @JoinColumn(name = "updated_by", referencedColumnName = "id_member", nullable = false)
    private Member updatedBy;

    @Override
    public Long getId() {
        return idSemester;
    }

    public Semester() {
        this.updatedAt = new Date();
    }

    public Semester(
            Member updatedBy,
            Integer year,
            Boolean isWinter,
            Date startOfSemester,
            Date endOfSemester,
            Date startOfMappingPayment,
            Date endOfMappingPayment
    ) {
        this.updatedAt = new Date();
        this.updatedBy = updatedBy;
        this.year = year;
        this.isWinter = isWinter;
        this.startOfSemester = startOfSemester;
        this.endOfSemester = endOfSemester;
        this.startOfMappingPayment = startOfMappingPayment;
        this.endOfMappingPayment = endOfMappingPayment;
    }


}
