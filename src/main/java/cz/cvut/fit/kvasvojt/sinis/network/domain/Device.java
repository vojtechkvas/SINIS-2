package cz.cvut.fit.kvasvojt.sinis.network.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import cz.cvut.fit.kvasvojt.sinis.network.domain.enums.DeviceTypeEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "device")
public class Device extends CreatedDeleted {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_device")
    private Long idDevice;


    @Column(name = "mac_address", columnDefinition = "macaddr", nullable = false)
    //@Column(name = "mac_address",  length = 30,  nullable = false)
    private String macAddress;

    @Column(name = "type", nullable = false)
    private DeviceTypeEnum type;

    @Column(name = "ipv6", columnDefinition = "inet", nullable = false)
    private InetAddress ipv6;

    @Column(name = "dns", columnDefinition = "inet", length = 30)
    private InetAddress dns;

    @Column(name = "last_activity", nullable = false)
    private LocalDateTime lastActivity = LocalDateTime.now();

    @Column(name = "description", nullable = false, length = 256)
    private String description;

    @Column(name = "enable_ip6", nullable = false)
    private boolean isEnableIp6;


    @ManyToOne
    @JoinColumn(name = "id_member")
    private Member member;

    @ManyToOne
    @JoinColumn(name = "id_ip_address")
    private IpAddress ipAddress;


    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "device")
    private List<BlockDevice> blockDevices;

    public Device() {
        super();
    }

    public Long getId() {
        return idDevice;
    }

}
