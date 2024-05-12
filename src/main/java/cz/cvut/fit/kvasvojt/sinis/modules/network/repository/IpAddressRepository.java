package cz.cvut.fit.kvasvojt.sinis.modules.network.repository;

import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.IpAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.net.InetAddress;
import java.util.Optional;

@Repository
public interface IpAddressRepository extends JpaRepository<IpAddress, Long> {


    @Query(value = "SELECT * FROM ip_address " +
            "WHERE ipv4 = :ipv4", nativeQuery = true)
    Optional<IpAddress> findByIPv4(@Param("ipv4") InetAddress ipv4);

    @Query("SELECT ipAll FROM IpAddress ipAll " +
            "WHERE ipAll NOT IN " +
            "(SELECT d.ipAddress FROM Device d WHERE d.deletedAt IS NULL) " +
            "ORDER BY ipAll.idIpAddress " +
            "LIMIT 1 "
    )
    Optional<IpAddress> findAvailable();

    boolean existsByIpv4(InetAddress ipv4);
}
