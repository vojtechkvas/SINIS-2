package cz.cvut.fit.kvasvojt.sinis.network.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(
        name = "port"
        /*    uniqueConstraints = {
                    @UniqueConstraint(name = "switch_already_has_this_port", columnNames = {"id_switch", "name"})
            }

         */
)
public class Port extends RecordableDeleteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_port")
    private Long idPort;

    @Column(name = "name", nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "id_switch", referencedColumnName = "id_switch", nullable = false)
    private Switch switchEntity;


    @ManyToOne
    @JoinColumn(name = "id_socket", referencedColumnName = "id_socket")
    private Socket socket;

    public Port() {
        super();
    }

    public Port(
            Member createdBy,
            String createdComment

    ) {
        super(createdBy, createdComment);
    }


    @Override
    public Long getId() {
        return idPort;
    }
}
