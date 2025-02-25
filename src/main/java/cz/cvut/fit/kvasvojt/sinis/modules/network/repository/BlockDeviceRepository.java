package cz.cvut.fit.kvasvojt.sinis.modules.network.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.BlockDevice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BlockDeviceRepository extends RecordableDeleteEntityJpaRepository<BlockDevice, Long> {

    @Query("SELECT e FROM BlockDevice e WHERE  " +
            " e.device.member.idMember = :idMember "

    )
    Iterable<BlockDevice> findByMemberId(Long idMember);


    Page<BlockDevice> findByDeviceIdAndDeletedAtIsNull(Pageable pageable , Long deviceId);

    Page<BlockDevice> findByDeviceId(Pageable pageable ,Long idMember);
}
