package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableMember;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "email_sinis_alias")
public class EmailSinisAlias extends RecordableMember {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_email_sinis_alias")
    private Long idEmailSinisAlias;

    @Column(name = "email", nullable = false, unique = true, length = 256)
    private String email;

    public EmailSinisAlias() {
        super();
    }


    @Override
    public Long getId() {
        return idEmailSinisAlias;
    }


}