package cz.cvut.fit.kvasvojt.sinis.modules.network.domain;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "block_device")
public class BlockDevice extends RecordableDeleteEntity implements Identifiable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_block_device")
    private Long idBlockDevice;

    @ManyToOne
    @JoinColumn(name = "id_device", nullable = false)
    private Device device;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "blocked_end", nullable = false)
    private LocalDateTime blockedEnd;

    @Column(name = "message_for_block_member", nullable = false, length = 256)
    private String messageForBlockMember;

    public BlockDevice() {
        super();
    }

    public Long getId() {
        return idBlockDevice;
    }
}
