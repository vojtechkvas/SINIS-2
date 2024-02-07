package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.BlockMembership;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.BlockMembershipRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class BlockMembershipService extends CrudServiceImpl<BlockMembership> {
    private final BlockMembershipRepository blockMembershipRepository;

    public BlockMembershipService(BlockMembershipRepository blockMembershipRepository) {
        this.blockMembershipRepository = blockMembershipRepository;
    }

    @Override
    protected JpaRepository<BlockMembership, Long> getRepository() {
        return this.blockMembershipRepository;
    }


    public Iterable<BlockMembership> readByMemberId(Long memberId) {
        return blockMembershipRepository.findByMemberId(memberId);
    }

}
