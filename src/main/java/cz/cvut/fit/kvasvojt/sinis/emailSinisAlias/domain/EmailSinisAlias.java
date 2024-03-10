package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "email_sinis_alias")
public class EmailSinisAlias extends CreatedDeleted {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_email_sinis_alias")
    private Long idEmailSinisAlias;

    @ManyToOne
    @JoinColumn(name = "id_member", nullable = false)
    private Member member;

    @Column(name = "email", nullable = false)
    private String email;
    public EmailSinisAlias() {
        super();
    }


    @Override
    public Long getId() {
        return idEmailSinisAlias;
    }


}