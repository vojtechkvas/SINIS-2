package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Vote;
import cz.cvut.fit.kvasvojt.sinis.election.repository.VoteRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.TimeConflictException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class VoteService extends AbstractService<Vote> {
    private VoteRepository voteRepository;

    public VoteService(VoteRepository voteRepository) {
        this.voteRepository = voteRepository;
    }

    @Override
    protected JpaRepository<Vote, Long> getRepository() {
        return this.voteRepository;
    }


    public Iterable<Vote> getByElectionId(Long electionsId) {

            return voteRepository.findByElectionId(electionsId);

    }

    @Override
    public Vote create(Vote e) {

        if (!(e.getElection().getElectionStart().isBefore(LocalDateTime.now()) && LocalDateTime.now().isBefore(e.getElection().getElectionStop()))) {
            throw new TimeConflictException("Time conflict vote can be created between: " + e.getElection().getCandidateStart() + " " + e.getElection().getCandidateStop());
        }

        return super.create(e);
    }
}
