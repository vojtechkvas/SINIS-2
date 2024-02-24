package cz.cvut.fit.kvasvojt.sinis.network.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.network.domain.BlockDevice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlockDeviceRepository extends MyInterfaceDeleteJpaRepository<BlockDevice, Long> {

    @Query("SELECT e FROM BlockDevice e WHERE  " +
            " e.device.member.idMember = :memberId "

    )
    List<BlockDevice> findByMemberId(Long memberId);

    @Query("SELECT e FROM BlockDevice e WHERE  " +
            " e.device.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<BlockDevice> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM BlockDevice e WHERE  " +
            " e.device.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<BlockDevice> findByMemberIdNotDeleted(Long memberId);

    Iterable<BlockDevice> findByDeviceIdAndDeletedAtIsNull(Long deviceId);

    Iterable<BlockDevice> findByDeviceId(Long memberId);
}
