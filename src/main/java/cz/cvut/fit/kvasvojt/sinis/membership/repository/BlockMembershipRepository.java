package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.BlockMembership;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedAndMemberJpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BlockMembershipRepository extends CreatedDeletedAndMemberJpaRepository<BlockMembership, Long> {

    @Query("SELECT COUNT(bm) > 0 FROM BlockMembership bm " +
            "WHERE bm.member = :member " +
            "AND CURRENT_TIMESTAMP < bm.blockedEnd " +
            "AND bm.deletedAt IS NULL  " +
            " "

    )
    boolean isBlock(Member member);
}
