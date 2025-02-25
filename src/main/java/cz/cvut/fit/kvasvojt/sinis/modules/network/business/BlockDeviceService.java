package cz.cvut.fit.kvasvojt.sinis.modules.network.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.BlockDevice;
import cz.cvut.fit.kvasvojt.sinis.modules.network.repository.BlockDeviceRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    public Page<BlockDevice> getByDeviceId(Pageable pageable , Long idMember, boolean isNotDeleted) {
        if (isNotDeleted) {
            return blockMembershipRepository.findByDeviceIdAndDeletedAtIsNull(pageable, idMember);
        } else {
            return blockMembershipRepository.findByDeviceId(pageable, idMember);
        }
    }
}
