package cz.cvut.fit.kvasvojt.sinis.member.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.Identifiable;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "university", uniqueConstraints = {
        @UniqueConstraint(name = "university_university", columnNames = {"university"}),
        @UniqueConstraint(name = "university_university_en", columnNames = {"university_en"})
})
public class University implements Identifiable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_university")
    private Long idUniversity;

    @Column(name = "university", nullable = false, unique = true, length = 256)
    private String university;

    @Column(name = "university_en", nullable = false, unique = true, length = 256)
    private String universityEn;

    public University() {
    }

    public University(String university, String universityEn) {
        this.university = university;
        this.universityEn = universityEn;
    }

    @Override
    public Long getId() {
        return idUniversity;
    }
}
