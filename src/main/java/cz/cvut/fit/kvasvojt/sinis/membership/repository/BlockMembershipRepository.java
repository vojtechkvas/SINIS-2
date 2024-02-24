package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.AssociateFaculty;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.BlockMembership;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlockMembershipRepository extends MyInterfaceDeleteJpaRepository<BlockMembership, Long> {
    List<BlockMembership> findByMemberId(Long memberId);

    Iterable<BlockMembership> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
