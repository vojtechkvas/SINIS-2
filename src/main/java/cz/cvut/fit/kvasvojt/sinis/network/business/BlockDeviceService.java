package cz.cvut.fit.kvasvojt.sinis.network.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.BlockDevice;
import cz.cvut.fit.kvasvojt.sinis.network.repository.BlockDeviceRepository;
import org.springframework.stereotype.Service;

@Service
public class BlockDeviceService extends AbstractDeletedService<BlockDevice> {
    private final BlockDeviceRepository blockMembershipRepository;

    public BlockDeviceService(BlockDeviceRepository blockMembershipRepository) {
        this.blockMembershipRepository = blockMembershipRepository;
    }

    @Override
    protected CreatedDeletedJpaRepository<BlockDevice, Long> getRepository() {
        return this.blockMembershipRepository;
    }


    public Iterable<BlockDevice> getByMemberId(Long idMember) {
        return blockMembershipRepository.findByMemberId(idMember);
    }

    public Iterable<BlockDevice> getByDeviceId(Long idMember, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return blockMembershipRepository.findByDeviceIdAndDeletedAtIsNull(idMember);
        } else {
            return blockMembershipRepository.findByDeviceId(idMember);
        }
    }
}
