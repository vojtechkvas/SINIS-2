package cz.cvut.fit.kvasvojt.sinis.modules.session.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.session.domain.SessionAddress;
import cz.cvut.fit.kvasvojt.sinis.modules.session.repository.SessionAddressRepository;
import org.springframework.stereotype.Service;

@Service
public class SessionAddressService extends AbstractService<SessionAddress> {
    private final SessionAddressRepository sessionAddressRepository;

    public SessionAddressService(SessionAddressRepository sessionAddressRepository) {
        this.sessionAddressRepository = sessionAddressRepository;
    }

    @Override
    protected IdJpaRepository<SessionAddress, Long> getRepository() {
        return this.sessionAddressRepository;
    }
}
