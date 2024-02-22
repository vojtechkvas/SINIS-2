package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.repository.CandidateRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class CandidateService extends AbstractDeleteService<Candidate> {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    @Override
    protected JpaRepository<Candidate, Long> getRepository() {
        return this.candidateRepository;
    }

    public Iterable<Candidate> readByMemberId(Long memberId) {
        return candidateRepository.findByMemberId(memberId);
    }
}
