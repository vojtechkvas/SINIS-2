package cz.cvut.fit.kvasvojt.sinis.membership.domain;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "block_membership")
public class BlockMembership extends CreatedDeleted implements EntityWithId {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_block_membership")
    private Long idBlockMembership;

    @ManyToOne
    @JoinColumn(name = "id_member")
    private Member member;

    @JoinColumn(name = "block_minutes")
    private int blockMinutes;

    @ManyToOne
    @JoinColumn(name = "id_membership_type")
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
