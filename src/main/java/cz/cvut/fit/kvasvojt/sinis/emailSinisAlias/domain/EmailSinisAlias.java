package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "email_sinis_alias")
public class EmailSinisAlias extends CreatedDeleted {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_transaction")
    private Long idTransaction;

    @ManyToOne
    @JoinColumn(name = "id_member", nullable = false)
    private Member member;

    @Column(name = "email", nullable = false)
    private String email;
    public EmailSinisAlias() {
        super();
    }

    public EmailSinisAlias(
            Member createdBy,
            String createdComment,
            Member member,
            String email
    ) {
        super(createdBy, createdComment);

        this.member = member;
        this.email = email;
    }

    @Override
    public Long getId() {
        return idTransaction;
    }


}