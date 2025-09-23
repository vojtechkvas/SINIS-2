package cz.cvut.fit.kvasvojt.sinis.modules.network.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.InetAddress;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "static_ip_address"
        // uniqueConstraints = @UniqueConstraint(name = "unique_ipv4", columnNames = "ip_address")
)
public class StaticIpAddress extends RecordableDeleteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_static_ip_address")
    private Long idStaticIpAddress;

    @Column(name = "ip_address", columnDefinition = "inet", nullable = false)
    private InetAddress ipAddress;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_ip_pool", referencedColumnName = "id_ip_pool", nullable = false)
    private IpPool ipPool;

    @Column(name = "is_assignable", nullable = false)
    private boolean isAssignable = false;

    public StaticIpAddress(
            InetAddress ipAddress,
            IpPool ipPool
    ) {
        this.ipAddress = ipAddress;
        this.ipPool = ipPool;

    }

    public StaticIpAddress() {

    }

    @Override
    public Long getId() {
        return idStaticIpAddress;
    }
}
