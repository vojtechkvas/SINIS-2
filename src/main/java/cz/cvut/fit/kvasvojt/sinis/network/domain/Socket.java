package cz.cvut.fit.kvasvojt.sinis.network.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Room;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "socket")
public class Socket extends RecordableDeleteEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_socket")
    private Long idSocket;


    @Column(name = "name", nullable = false)
    private String name;

    //  @OneToMany(mappedBy = "socket")
    //  private List<Port> ports = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "id_room", referencedColumnName = "id_room", nullable = false)
    private Room room;

    public Socket() {
        super();
    }

    public Socket(
            String name
    ) {
        this.name = name;
    }

    @Override
    public Long getId() {
        return idSocket;
    }
}
