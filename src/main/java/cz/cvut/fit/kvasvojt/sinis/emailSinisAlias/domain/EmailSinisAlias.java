package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.MemberRecord;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "email_sinis_alias")
public class EmailSinisAlias extends MemberRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_email_sinis_alias")
    private Long idEmailSinisAlias;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    public EmailSinisAlias() {
        super();
    }


    @Override
    public Long getId() {
        return idEmailSinisAlias;
    }


}