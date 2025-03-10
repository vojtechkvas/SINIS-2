package cz.cvut.fit.kvasvojt.sinis.modules.network.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "static_ip_address_associated")
public class StaticIpAddressAssociated extends RecordableDeleteEntity implements Identifiable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_static_ip_address_associated")
    private Long idStaticIpAddressAssociated;

    @ManyToOne
    @JoinColumn(name = "id_device", nullable = false)
    private Device device;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_static_ip_address", nullable = false )
    private StaticIpAddress staticIpAddress;

    public StaticIpAddressAssociated() {
        super();
    }

    public Long getId() {
        return idStaticIpAddressAssociated;
    }
}
