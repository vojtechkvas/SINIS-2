package cz.cvut.fit.kvasvojt.sinis.modules.network.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.InetAddress;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "ip_pool", uniqueConstraints = @UniqueConstraint(name = "unique_ipv4", columnNames = "ip_address"))
public class IpPool extends RecordableDeleteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_ip_pool")
    private Long idIpPool;

    @Column(name = "name",  unique = true, nullable = false)
    private String name;


    @Override
    public Long getId() {
        return idIpPool;
    }
}
