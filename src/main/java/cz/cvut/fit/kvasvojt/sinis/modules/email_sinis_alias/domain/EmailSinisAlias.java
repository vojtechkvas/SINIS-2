package cz.cvut.fit.kvasvojt.sinis.modules.email_sinis_alias.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "email_sinis_alias", uniqueConstraints = @UniqueConstraint(name = "unique_email", columnNames = "email"))

public class EmailSinisAlias extends RecordableMember {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_email_sinis_alias")
    private Long idEmailSinisAlias;

    @Column(name = "email", nullable = false, length = 256)
    private String email;

    public EmailSinisAlias() {
        super();
    }


    @Override
    public Long getId() {
        return idEmailSinisAlias;
    }


}