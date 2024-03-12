package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.BlockMembership;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlockMembershipRepository extends CreatedDeletedJpaRepository<BlockMembership, Long> {
    Iterable<BlockMembership> findByMemberId(Long memberId);

    Iterable<BlockMembership> findByMemberIdAndDeletedAtIsNull(Long memberId);


    @Query("SELECT COUNT(bm) > 0 FROM BlockMembership bm " +
            "WHERE bm.member = :member " +
            "AND CURRENT_TIMESTAMP < bm.blockedEnd " +
            "AND bm.deletedAt IS NULL  " +
            " "

    )
    boolean isBlock(Member member);
}
