package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.BlockMembership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlockMembershipRepository extends JpaRepository<BlockMembership, Long> {
    List<BlockMembership> findByMemberId(Long memberId);
}
