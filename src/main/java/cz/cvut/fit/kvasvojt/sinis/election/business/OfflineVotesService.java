package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.domain.OfflineVotes;
import cz.cvut.fit.kvasvojt.sinis.election.repository.OfflineVotesRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.TimeConflictException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OfflineVotesService extends AbstractDeleteService<OfflineVotes> {
    private final OfflineVotesRepository offlineVotesRepository;

    @Autowired
    public OfflineVotesService(OfflineVotesRepository offlineVotesRepository) {
        this.offlineVotesRepository = offlineVotesRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<OfflineVotes, Long> getRepository() {
        return this.offlineVotesRepository;
    }


    public Iterable<OfflineVotes> getByCandidateId(Long candidateId, boolean isNotDeleted) {
        if (isNotDeleted) {
            return offlineVotesRepository.findByCandidateIdAndDeletedAtIsNull(candidateId);
        } else {
            return offlineVotesRepository.findByCandidateId(candidateId);
        }
    }

    public boolean isTimeOfPublish(OfflineVotes e) {

        if (e.getCandidate().getElection().getResultPublish().isBefore(LocalDateTime.now())) {
            return true;
        }
        return false;
    }

    @Override
    public OfflineVotes create(OfflineVotes ov) {

        if (offlineVotesRepository.existsByCandidateIdAndDeletedAtIsNull(ov.getCandidate().getIdCandidate())) {
            throw new EntityAlreadyAssignedException("Candidate already has offline votes, maybe try to delete them.");
        }

        return super.create(ov);
    }

    @Override
    public OfflineVotes getEntityById(Long id) {
        OfflineVotes offlineVotes = super.getEntityById(id);

        if (!isTimeOfPublish(offlineVotes)) {
            throw new TimeConflictException("Time conflict offlineVotes can be publish after: " + offlineVotes.getCandidate().getElection().getResultPublish());
        }


        return offlineVotes;
    }


    @Override
    public Iterable<OfflineVotes> getAll() {

        Iterable<OfflineVotes> offlineVotesIterable = super.getAll();

        for (OfflineVotes offlineVote : offlineVotesIterable) {
            if (!isTimeOfPublish(offlineVote)) {
                throw new TimeConflictException("Time conflict some offlineVotes can be publish after: " + offlineVote.getCandidate().getElection().getResultPublish());
            }
        }

        return offlineVotesIterable;
    }
}
