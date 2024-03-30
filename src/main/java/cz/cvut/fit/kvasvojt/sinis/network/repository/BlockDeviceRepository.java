package cz.cvut.fit.kvasvojt.sinis.network.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.BlockDevice;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BlockDeviceRepository extends CreatedDeletedJpaRepository<BlockDevice, Long> {

    @Query("SELECT e FROM BlockDevice e WHERE  " +
            " e.device.member.idMember = :idMember "

    )
    Iterable<BlockDevice> findByMemberId(Long idMember);


    Iterable<BlockDevice> findByDeviceIdAndDeletedAtIsNull(Long deviceId);

    Iterable<BlockDevice> findByDeviceId(Long idMember);
}
