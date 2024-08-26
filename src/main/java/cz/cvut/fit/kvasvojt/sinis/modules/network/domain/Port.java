package cz.cvut.fit.kvasvojt.sinis.modules.network.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "port")
public class Port extends RecordableDeleteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_port")
    private Long idPort;

    @Column(name = "name", nullable = false, length = 256)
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
