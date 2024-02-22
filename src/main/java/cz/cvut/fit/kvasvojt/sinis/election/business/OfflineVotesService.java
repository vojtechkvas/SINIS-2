package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.domain.*;
import cz.cvut.fit.kvasvojt.sinis.election.repository.OfflineVotesRepository;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Faculty;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class OfflineVotesService extends AbstractDeleteService<OfflineVotes> {
    private final OfflineVotesRepository offlineVotesRepository;

    @Autowired
    public OfflineVotesService(OfflineVotesRepository offlineVotesRepository) {
        this.offlineVotesRepository = offlineVotesRepository;
    }

    @Override
    protected JpaRepository<OfflineVotes, Long> getRepository() {
        return this.offlineVotesRepository;
    }

    /*
    public Iterable<OfflineVotes> readByMemberId(Long memberId) {
        return offlineVotesRepository.findByMemberId(memberId);
    }
*/

    public OfflineVotes create(Member member, Faculty faculty, Member createdBy, String createdComment) {

        OfflineVotes offlineVotes = new OfflineVotes(
                createdBy, createdComment
        );

         offlineVotes =  create(offlineVotes);
        return offlineVotes ;
    }
}
