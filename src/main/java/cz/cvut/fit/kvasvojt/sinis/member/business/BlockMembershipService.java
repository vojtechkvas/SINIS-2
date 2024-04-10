package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.BlockMembership;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.repository.BlockMembershipRepository;
import org.springframework.stereotype.Service;

@Service
public class BlockMembershipService extends AbstractMemberService<BlockMembership> {
    private final BlockMembershipRepository blockMembershipRepository;

    public BlockMembershipService(BlockMembershipRepository blockMembershipRepository) {
        this.blockMembershipRepository = blockMembershipRepository;
    }

    @Override
    protected MemberRecordJpaRepository<BlockMembership, Long> getRepository() {
        return this.blockMembershipRepository;
    }

    public boolean isBlockByMembership(Member e) {
        return blockMembershipRepository.isBlock(e);
    }
}
