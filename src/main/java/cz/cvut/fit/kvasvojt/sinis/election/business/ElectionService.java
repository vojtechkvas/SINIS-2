package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.repository.CandidateResult;
import cz.cvut.fit.kvasvojt.sinis.election.repository.ElectionRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;
import org.springframework.stereotype.Service;

@Service
public class ElectionService extends AbstractDeletedService<Election> {
    private final ElectionRepository electionRepository;

    public ElectionService(ElectionRepository electionRepository) {
        this.electionRepository = electionRepository;
    }

    @Override
    protected CreatedDeletedJpaRepository<Election, Long> getRepository() {
        return this.electionRepository;
    }


    public Iterable<CandidateResult> getCandidateResult(Long electionId) {
        return electionRepository.findCandidateResultByElectionId(electionId);
    }

    public boolean isElectionFraudPresent(Long electionId) {
/*
        System.out.println( electionRepository.isElectionFraudPresent2(electionId)  );
        System.out.println( electionRepository.isElectionFraudPresent22(electionId)  );
        System.out.println( electionRepository.isElectionFraudPresent3(electionId)  );
*/
        return electionRepository.isElectionFraudPresent(electionId);
    }

    public boolean existsCandidateWithoutOfflineVotes(Election election) {
        return electionRepository.existsCandidateWithoutOfflineVotes(election);
    }
}
