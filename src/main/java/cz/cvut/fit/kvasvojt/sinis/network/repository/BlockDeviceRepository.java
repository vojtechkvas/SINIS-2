package cz.cvut.fit.kvasvojt.sinis.network.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.BlockDevice;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlockDeviceRepository extends CreatedDeletedJpaRepository<BlockDevice, Long> {

    @Query("SELECT e FROM BlockDevice e WHERE  " +
            " e.device.member.idMember = :memberId "

    )
    Iterable<BlockDevice> findByMemberId(Long memberId);

    @Query("SELECT e FROM BlockDevice e WHERE  " +
            " e.device.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL  " +
            "   "

    )
    Iterable<BlockDevice> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM BlockDevice e WHERE  " +
            " e.device.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL  " +
            "   "
    )
    Iterable<BlockDevice> findByMemberIdNotDeleted(Long memberId);

    Iterable<BlockDevice> findByDeviceIdAndDeletedAtIsNull(Long deviceId);

    Iterable<BlockDevice> findByDeviceId(Long memberId);
}
