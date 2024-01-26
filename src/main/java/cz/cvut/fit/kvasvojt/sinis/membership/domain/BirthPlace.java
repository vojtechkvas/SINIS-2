package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

@Data
@Entity
@Table(name = "birth_place")
public class BirthPlace implements EntityWithId{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_birth_place")
    private Long idBirthPlace;

    @ManyToOne
    @JoinColumn(name = "id_country", referencedColumnName = "id_country", nullable = false)
    private Country country;

    @Column(name = "city", nullable = false, length = 100)
    private String city;



    @Override
    public Long getId() {
        return this.idBirthPlace;
    }

    @Getter
    public enum PreferredLangEnum {
        CZ("cz"),
        ENG("eng");

        private final String value;

        PreferredLangEnum(String value) {
            this.value = value;
        }

    }
}
