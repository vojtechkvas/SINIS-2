package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.domain.ValidVoters;
import cz.cvut.fit.kvasvojt.sinis.election.repository.ValidVotersRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class ValidVotersService extends AbstractService<ValidVoters> {
    private final ValidVotersRepository validVotersRepository;

    public ValidVotersService(ValidVotersRepository validVotersRepository) {
        this.validVotersRepository = validVotersRepository;
    }

    @Override
    protected JpaRepository<ValidVoters, Long> getRepository() {
        return this.validVotersRepository;
    }

}
