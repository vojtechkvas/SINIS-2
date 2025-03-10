package cz.cvut.fit.kvasvojt.sinis.modules.network.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.enums.DeviceTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.modules.session.domain.Session;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "device")
public class Device extends RecordableMember {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_device")
    private Long idDevice;

    @Column(name = "mac_address", nullable = false, length = 17)
    @Pattern(regexp = "^([0-9a-f]{2}:){5}([0-9a-f]{2})$", message = "Invalid MAC address format")
    private String macAddress;

    @Column(name = "type", nullable = false, length = 256)
    private DeviceTypeEnum type;

    //  @Column(name = "ipv6", columnDefinition = "inet", length = 256)
    //  private InetAddress ipv6Address;

    @Column(name = "dns", length = 256)
    private String dns;

    @Column(name = "last_activity", nullable = false)
    private LocalDateTime lastActivity = LocalDateTime.now();

    @Column(name = "description", nullable = false, length = 256)
    private String description;

    @Column(name = "is_enable_ipv6", nullable = false)
    private boolean isEnableIpv6;

    @ToString.Exclude
    @OneToMany(mappedBy = "device", fetch = FetchType.EAGER, orphanRemoval = true, cascade = CascadeType.REMOVE)
    private List<StaticIpAddressAssociated> staticIpAddressAssociateds;


    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "device")
    private Collection<BlockDevice> blockDevices;

    @ToString.Exclude
    @OneToMany(mappedBy = "device", cascade = CascadeType.ALL)
    private Collection<Session> sessions;

    public Device() {
        super();
    }

    @Override
    public Long getId() {
        return idDevice;
    }


    @Override
    protected void myPersist() {

        String macRegex = "^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$";
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(macRegex);

        if (!pattern.matcher(macAddress).matches()) {
            throw new IllegalArgumentException("Invalid MAC address format: " + macAddress);
        }


        this.macAddress = macAddress.toLowerCase();
        this.macAddress = macAddress.replace("-", ":");
    }
}
