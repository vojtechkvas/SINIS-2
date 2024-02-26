package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.CandidateResultGetDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.repository.CandidateResult;
import cz.cvut.fit.kvasvojt.sinis.election.repository.ElectionRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class ElectionService extends AbstractDeleteService<Election> {
    private final ElectionRepository electionRepository;

    public ElectionService(ElectionRepository electionRepository) {
        this.electionRepository = electionRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<Election, Long> getRepository() {
        return this.electionRepository;
    }




    public Iterable<Election> getDeleted(boolean isNotDeleted) {
        if (isNotDeleted) {
            return electionRepository.findByDeletedAtIsNotNull();
        } else {
            return getAll();
        }
    }

    public Iterable<CandidateResult> getCandidateResult(Long electionId) {
        return electionRepository.findCandidateResultByElectionId(electionId);
    }
}
