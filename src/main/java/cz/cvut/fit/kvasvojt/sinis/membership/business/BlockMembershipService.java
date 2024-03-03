package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.BlockMembership;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.BlockMembershipRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.stereotype.Service;

@Service
public class BlockMembershipService extends AbstractDeleteService<BlockMembership> {
    private final BlockMembershipRepository blockMembershipRepository;

    public BlockMembershipService(BlockMembershipRepository blockMembershipRepository) {
        this.blockMembershipRepository = blockMembershipRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<BlockMembership, Long> getRepository() {
        return this.blockMembershipRepository;
    }


    public Iterable<BlockMembership> getByMemberId(Long memberId) {
        return blockMembershipRepository.findByMemberId(memberId);
    }

    public Iterable<BlockMembership> getByMemberId(Long memberId, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return blockMembershipRepository.findByMemberIdAndDeletedAtIsNull(memberId);
        } else {
            return blockMembershipRepository.findByMemberId(memberId);
        }
    }

    public boolean isBlockByMembership(Member e) {
        return blockMembershipRepository.isBlock(e);
    }

}
