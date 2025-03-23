package cz.cvut.fit.kvasvojt.sinis.modules.session.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.session.domain.SessionAddress;
import org.springframework.stereotype.Repository;

@Repository
public interface SessionAddressRepository extends IdJpaRepository<SessionAddress, Long> {

}
