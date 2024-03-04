package cz.cvut.fit.kvasvojt.sinis.network.domain;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.session.domain.Session;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "block_device")
public class BlockDevice extends CreatedDeleted implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_block_device")
    private Long idBlockDevice;

    @ManyToOne
    @JoinColumn(name = "id_device", nullable = false)
    private Device device;


    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "blocked_end", nullable = false)
    private LocalDateTime blockedEnd;

    @Column(name = "message_for_block_member", nullable = false, length = 100)
    private String messageForBlockMember;



    /*
    @ToString.Exclude
    @OneToMany(cascade = CascadeType.REMOVE, orphanRemoval = true, mappedBy = "member")
    private List<Session> sessions;
    */
    public BlockDevice() {
        super();
    }

    public Long getId() {
        return idBlockDevice;
    }
}
