package cz.cvut.fit.kvasvojt.sinis.modules.election.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.modules.election.repository.CandidateRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.election.repository.CommissarRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CandidateService extends AbstractMemberService<Candidate> {

    private final CandidateRepository candidateRepository;
    private final CommissarRepository commissarRepository;

    public CandidateService(CandidateRepository candidateRepository, CommissarRepository commissarRepository) {
        this.candidateRepository = candidateRepository;
        this.commissarRepository = commissarRepository;
    }

    @Override
    protected MemberRecordJpaRepository<Candidate, Long> getRepository() {
        return this.candidateRepository;
    }

    public void addVoteTo(Candidate candidate) {
        candidate.addVote();
        this.update(candidate);
    }

    @Override
    public Candidate create(Candidate e) {

        if (!(e.getElection().getCandidateStart().isBefore(LocalDateTime.now()) && LocalDateTime.now().isBefore(e.getElection().getCandidateStop()))) {
            throw new TimeConflictException("Time conflict candidate can be created between: " + e.getElection().getCandidateStart() + " and " + e.getElection().getCandidateStop());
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
