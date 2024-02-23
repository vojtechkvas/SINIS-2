package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.repository.CandidateRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.business.exception.TimeConflictException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CandidateService extends AbstractDeleteService<Candidate> {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<Candidate, Long> getRepository() {
        return this.candidateRepository;
    }

    public Iterable<Candidate> readByMemberId(Long memberId) {
        return candidateRepository.findByMemberId(memberId);
    }



    public void addVoteTo(Long candidateId) {
        Candidate candidate = getEntityById(candidateId);

        candidate.addVote();

        this.update(candidate);
    }

    @Override
    public Candidate create(Candidate e) {

        if (!(e.getElection().getCandidateStart().isBefore(LocalDateTime.now()) && LocalDateTime.now().isBefore(e.getElection().getCandidateStop()))) {
            throw new TimeConflictException("Time conflict candidate can be created between: " + e.getElection().getCandidateStart() + " " + e.getElection().getCandidateStop());
        }

        if (candidateRepository.existsByMemberIdAndElectionId(e.getMember().getIdMember(), e.getElection().getIdElection())) {
            throw new EntityAlreadyAssignedException("Member is already candidate in this election.");
        }

        return super.create(e);
    }

    public Iterable<Candidate> getByElectionId(Long electionId, boolean isNotDeleted) {
        if (isNotDeleted) {
            return candidateRepository.findByElectionIdAndDeletedAtIsNull(electionId);
        } else {
            return candidateRepository.findByElectionId(electionId);
        }
    }
}
