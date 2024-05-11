package cz.cvut.fit.kvasvojt.sinis.modules.session.domain;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Port;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "session")
public class Session extends RecordableEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_session")
    private Long idSession;

    @Column(name = "session_start", nullable = false)
    private LocalDateTime sessionStart;

    @Column(name = "session_stop", nullable = false)
    private LocalDateTime sessionStop;

    @Column(name = "mac_address", nullable = false, length = 17)
    @Pattern(regexp = "^([0-9a-f]{2}[:]){5}([0-9a-f]{2})$", message = "Invalid MAC address format")
    private String macAddress;

    @Column(name = "session_id", nullable = false)
    private Integer sessionId;

    @Column(name = "ipv4", columnDefinition = "inet", length = 256)
    private InetAddress ipv4;

    @Column(name = "ipv6", columnDefinition = "inet", length = 256)
    private InetAddress ipv6;

    @Column(name = "switch_name", length = 256)
    private String switchName;

    @Column(name = "port_name", length = 256)
    private String portName;

    @ManyToOne
    @JoinColumn(name = "id_port")
    private Port port;

    @ManyToOne
    @JoinColumn(name = "id_device")
    private Device device;

    @OneToMany(mappedBy = "session", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<SessionAddress> addresses = new ArrayList<>();

    public Session() {
        super();
    }

    public Long getId() {
        return idSession;
    }


    @PrePersist
    public void enforceMacAddress() {

        String macRegex = "^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$";
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(macRegex);

        if (!pattern.matcher(macAddress).matches()) {
            throw new IllegalArgumentException("Invalid MAC address format: " + macAddress);
        }

        this.macAddress = macAddress.toLowerCase();
        this.macAddress = macAddress.replace("-", ":");
    }
}
