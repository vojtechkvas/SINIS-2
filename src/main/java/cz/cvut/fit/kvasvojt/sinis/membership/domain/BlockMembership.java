package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeletedAndMember;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.MembershipType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "block_membership")
public class BlockMembership extends CreatedDeletedAndMember {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_block_membership")
    private Long idBlockMembership;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "blocked_end", nullable = false)
    private LocalDateTime blockedEnd;

    @ManyToOne
    @JoinColumn(name = "id_membership_type", nullable = false)
    private MembershipType membershipType;

    @Column(name = "message_for_block_member", nullable = false, length = 100)
    private String messageForBlockMember;

    public BlockMembership() {
        super();
    }

    public Long getId() {
        return idBlockMembership;
    }
}
