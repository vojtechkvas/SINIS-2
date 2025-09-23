package cz.cvut.fit.kvasvojt.sinis.modules.network.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.StaticIpAddress;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.net.InetAddress;
import java.util.Optional;

@Repository
public interface StaticIpAddressRepository extends RecordableDeleteEntityJpaRepository<StaticIpAddress, Long> {


    @Query("SELECT ipAll FROM StaticIpAddress ipAll " +
            "WHERE ipAll.ipAddress = :ipAddress " +
            "AND ipAll.deletedAt IS NULL ")
    Optional<StaticIpAddress> findByIpAddress(@Param("ipAddress") InetAddress ipAddress);


    boolean existsByIpAddress(InetAddress ipv4);

    @Query("SELECT COUNT(e) > 0 FROM StaticIpAddress e " +
            "WHERE e.deletedAt IS NULL  " +
            "AND e.ipAddress = :ipAddress "
    )
    boolean existActiveStaticIpAddress(@Param("ipAddress") InetAddress ipAddress);

}
