package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.repository.CandidateRepository;
import cz.cvut.fit.kvasvojt.sinis.election.repository.CommissarRepository;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedAndMemberJpaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CandidateService extends AbstractDeletedAndMemberService<Candidate> {

    private final CandidateRepository candidateRepository;
    private final CommissarRepository commissarRepository;

    public CandidateService(CandidateRepository candidateRepository, CommissarRepository commissarRepository) {
        this.candidateRepository = candidateRepository;
        this.commissarRepository = commissarRepository;
    }

    @Override
    protected CreatedDeletedAndMemberJpaRepository<Candidate, Long> getRepository() {
        return this.candidateRepository;
    }

    public Iterable<Candidate> getByMemberId(Long memberId) {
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

        if (existsValid(e.getElection(), e.getMember())) {
            throw new EntityAlreadyAssignedException("Member is already candidate in this election.");
        }

        if (commissarRepository.existsValid(e.getElection(), e.getMember())) {
            throw new EntityAlreadyAssignedException("Member is already commissar in this election.");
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

    public boolean existsValid(Election election, Member member) {
        return candidateRepository.existsValid(election, member);
    }
}
