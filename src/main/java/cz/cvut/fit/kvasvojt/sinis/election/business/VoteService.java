package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Vote;
import cz.cvut.fit.kvasvojt.sinis.election.repository.VoteRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;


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

}
