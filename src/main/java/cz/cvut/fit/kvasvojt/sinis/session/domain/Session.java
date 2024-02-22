package cz.cvut.fit.kvasvojt.sinis.session.domain;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.Created;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Port;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.MembershipType;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Type;
import org.hibernate.dialect.PostgreSQLCastingInetJdbcType;
import org.hibernate.dialect.PostgreSQLInetJdbcType;

import javax.crypto.Mac;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.time.LocalDateTime;
import java.util.UUID;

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


    @Column(name = "ipv4", columnDefinition = "inet", nullable = true, length = 256)
    private InetAddress ipv4;

    @Column(name = "ipv6", columnDefinition = "inet", nullable = true, length = 256)
    private InetAddress ipv6;

    private String switchName;

    private String postName;

    @ManyToOne
    @JoinColumn(name = "id_port", nullable = true)
    private Port port;

    @ManyToOne
    @JoinColumn(name = "id_device", nullable = true)
    private Device device;


    public Session() {
        super();
    }

    public Long getId() {
        return idSession;
    }
}
