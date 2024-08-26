package cz.cvut.fit.kvasvojt.sinis.modules.session.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.InetAddress;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "session_address")
public class SessionAddress extends RecordableEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_session_address")
    private Long idSessionAddress;

    @Column(name = "start_at", nullable = false)
    private LocalDateTime startAt;

    @Column(name = "end_at")
    private LocalDateTime endAt;

    @Column(name = "address", columnDefinition = "inet", length = 256, nullable = false)
    private InetAddress address;

    @ManyToOne
    @JoinColumn(name = "session_id", nullable = false)
    private Session session;

    public SessionAddress() {
        super();
    }

    public Long getId() {
        return idSessionAddress;
    }


}
