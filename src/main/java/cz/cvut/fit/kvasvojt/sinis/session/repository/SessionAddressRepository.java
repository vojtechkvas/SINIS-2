package cz.cvut.fit.kvasvojt.sinis.session.repository;

import cz.cvut.fit.kvasvojt.sinis.session.domain.SessionAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SessionAddressRepository extends JpaRepository<SessionAddress, Long> {

}
