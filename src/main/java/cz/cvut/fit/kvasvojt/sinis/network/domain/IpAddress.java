package cz.cvut.fit.kvasvojt.sinis.network.domain;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import jakarta.persistence.*;
import lombok.Data;

import java.net.InetAddress;

@Data
@Entity
@Table(name = "ip_address")
public class IpAddress implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ip_address")
    private Long idIpAddress;

    // @Column(name = "ipv4", nullable = false, length = 20)

    @Column(name = "ipv4", columnDefinition = "inet", unique = true, nullable = false)
    private InetAddress ipv4;

    public IpAddress(
            InetAddress ipv4
    ) {
        this.ipv4 = ipv4;
    }

    public IpAddress() {

    }

    @Override
    public Long getId() {
        return idIpAddress;
    }
}
