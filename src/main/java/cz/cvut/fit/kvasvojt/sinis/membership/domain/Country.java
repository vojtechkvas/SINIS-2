package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "country", uniqueConstraints =
        {
                @UniqueConstraint(name = "unique_constraint_country_short", columnNames = "country_short"),
                @UniqueConstraint(name = "unique_constraint_country_long", columnNames = "country_long")
        })
public class Country implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_country")
    private Long idCountry;

    @Column(name = "country_short", nullable = false, length = 3)
    private String countryShort;

    @Column(name = "country_long", nullable = false, length = 35)
    private String countryLong;

    @Column(name = "priority", nullable = false, columnDefinition = "int default 100")
    private int priority = 100;

    public Country(String countryShort, String countryLong, int priority) {
        this.countryShort = countryShort;
        this.countryLong = countryLong;
        this.priority = priority;
    }

    public Country(String countryShort, String countryLong) {
        this.countryShort = countryShort;
        this.countryLong = countryLong;
    }

    public Country() {
    }


    @Override
    public Long getId() {
        return this.idCountry;
    }

}
