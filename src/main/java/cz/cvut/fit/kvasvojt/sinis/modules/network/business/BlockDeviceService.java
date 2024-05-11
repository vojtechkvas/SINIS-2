package cz.cvut.fit.kvasvojt.sinis.modules.network.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.BlockDevice;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.BlockDeviceRepository;
import org.springframework.stereotype.Service;

@Service
public class BlockDeviceService extends AbstractDeleteService<BlockDevice> {
    private final BlockDeviceRepository blockMembershipRepository;

    public BlockDeviceService(BlockDeviceRepository blockMembershipRepository) {
        this.blockMembershipRepository = blockMembershipRepository;
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<BlockDevice, Long> getRepository() {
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
