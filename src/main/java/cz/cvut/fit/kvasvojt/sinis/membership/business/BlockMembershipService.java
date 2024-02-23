package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.BlockMembership;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.BlockMembershipRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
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


    public Iterable<BlockMembership> readByMemberId(Long memberId) {
        return blockMembershipRepository.findByMemberId(memberId);
    }

    /**
    public BlockMembership delete(Member login, String comment, BlockMembership blockMembership) {
        blockMembership.delete(login, comment);
        blockMembership = getRepository().save(blockMembership);

        return blockMembership;
    }
     */
}
