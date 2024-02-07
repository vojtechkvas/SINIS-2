package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "semestr")
public class Semestr implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_semestr")
    private Long idSemestr;

    @Column(name = "year", nullable = false)
    private Integer year;

    @Column(name = "is_winter", nullable = false)
    private Boolean isWinter;

    @Column(name = "start_of_semestr", nullable = false)
    private Date startOfSemestr;

    @Column(name = "end_of_semestr", nullable = false)
    private Date endOfSemestr;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at", nullable = false)
    private Date updatedAt;

    @ManyToOne
    @JoinColumn(name = "updated_by", referencedColumnName = "id_member", nullable = false)
    private Member updatedBy;

    @Override
    public Long getId() {
        return idSemestr;
    }

    public Semestr() {
        this.updatedAt = new Date();
    }

}
