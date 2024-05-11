package cz.cvut.fit.kvasvojt.sinis.modules.session.repository;

import cz.cvut.fit.kvasvojt.sinis.modules.session.domain.SessionAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SessionAddressRepository extends JpaRepository<SessionAddress, Long> {

}
