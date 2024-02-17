package cz.cvut.fit.kvasvojt.sinis.network.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.network.business.exception.DeviceIsAlreadyTaken;
import cz.cvut.fit.kvasvojt.sinis.network.domain.BlockDevice;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.network.repository.BlockDeviceRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class BlockDeviceService extends AbstractDeleteService<BlockDevice> {
    private final BlockDeviceRepository blockMembershipRepository;

    public BlockDeviceService(BlockDeviceRepository blockMembershipRepository) {
        this.blockMembershipRepository = blockMembershipRepository;
    }

    @Override
    protected JpaRepository<BlockDevice, Long> getRepository() {
        return this.blockMembershipRepository;
    }


    public Iterable<BlockDevice> readByMemberId(Long memberId) {
        return blockMembershipRepository.findByMemberId(memberId);
    }

    public Iterable<BlockDevice> readByMemberId(Long memberId, Boolean isDeletionRequested) {
        System.out.println( "isDeletionRequested" );
        if (isDeletionRequested){
            return blockMembershipRepository.findByMemberIdDeleted(memberId);
        }else {
            return blockMembershipRepository.findByMemberIdNotDeleted(memberId);
        }
    }

  /*
    public BlockDevice delete(Member login, String comment, BlockDevice blockMembership) {
        blockMembership.delete(login, comment);
        blockMembership = getRepository().save(blockMembership);

        return blockMembership;
    }
    */
}
