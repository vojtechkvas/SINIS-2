package cz.cvut.fit.kvasvojt.sinis.modules.election.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.modules.election.repository.CandidateResult;
import cz.cvut.fit.kvasvojt.sinis.modules.election.repository.ElectionRepository;
import org.springframework.stereotype.Service;

@Service
public class ElectionService extends AbstractDeleteService<Election> {
    private final ElectionRepository electionRepository;

    public ElectionService(ElectionRepository electionRepository) {
        this.electionRepository = electionRepository;
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<Election, Long> getRepository() {
        return this.electionRepository;
    }


    public Iterable<CandidateResult> getCandidateResult(Long electionId) {
        return electionRepository.findCandidateResultByElectionId(electionId);
    }

    public boolean isElectionFraudPresent(Long electionId) {
        return electionRepository.isElectionFraudPresent(electionId);
    }

    public boolean existsCandidateWithoutOfflineVotes(Election election) {
        return electionRepository.existsCandidateWithoutOfflineVotes(election);
    }
}
