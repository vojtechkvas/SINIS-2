package cz.cvut.fit.kvasvojt.sinis.session.domain;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.Created;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Port;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.InetAddress;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "session")
public class Session extends Created {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_session")
    private Long idSession;

    @Column(name = "session_start", nullable = false)
    private LocalDateTime sessionStart;

    @Column(name = "session_stop", nullable = false)
    private LocalDateTime sessionStop;

    @Column(name = "mac_address", columnDefinition = "macaddr", nullable = false, length = 256)
    private String macAddress;

    @Column(name = "radius", nullable = false)
    private Integer radius;


    @Column(name = "ipv4", columnDefinition = "inet", length = 256)
    private InetAddress ipv4;

    @Column(name = "ipv6", columnDefinition = "inet", length = 256)
    private InetAddress ipv6;

    @Column(name = "switch_name", columnDefinition = "inet", length = 256)
    private String switchName;

    @Column(name = "post_name", columnDefinition = "inet", length = 256)
    private String postName;

    @ManyToOne
    @JoinColumn(name = "id_port")
    private Port port;

    @ManyToOne
    @JoinColumn(name = "id_device")
    private Device device;


    public Session() {
        super();
    }

    public Long getId() {
        return idSession;
    }
}
