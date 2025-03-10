package cz.cvut.fit.kvasvojt.sinis.modules.network.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.StaticIpAddressAssociated;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StaticIpAddressAssociatedRepository extends RecordableDeleteEntityJpaRepository<StaticIpAddressAssociated, Long> {

    @Query("SELECT e FROM StaticIpAddressAssociated e WHERE  " +
            " e.device.member.idMember = :idMember "

    )
    Iterable<StaticIpAddressAssociated> findByMemberId(Long idMember);


    Page<StaticIpAddressAssociated> findByDeviceIdAndDeletedAtIsNull(Pageable pageable, Long deviceId);

    Page<StaticIpAddressAssociated> findByDeviceId(Pageable pageable, Long idMember);

    @Query("SELECT COUNT(sipa) > 0 FROM StaticIpAddressAssociated sipa " +
            "WHERE sipa.staticIpAddress.idStaticIpAddress = :idStaticIpAddress " +
            "AND sipa.deletedAt IS NULL")
    boolean isTaken(@Param("idStaticIpAddress") Long idStaticIpAddress);

}
