package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.AssociateFaculty;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.BlockMembership;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Membership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BlockMembershipRepository extends MyInterfaceDeleteJpaRepository<BlockMembership, Long> {
    List<BlockMembership> findByMemberId(Long memberId);

    Iterable<BlockMembership> findByMemberIdAndDeletedAtIsNull(Long memberId);


    @Query("SELECT COUNT(bm) > 0 FROM BlockMembership bm " +
            "WHERE bm.member = :member " +
            "AND CURRENT_TIMESTAMP < bm.blockedEnd " +
            "AND bm.deletedAt IS NULL AND bm.deletedBy IS NULL " +
            "AND bm.deletedComment IS NULL "

    )
    boolean isBlock(Member member);
}
