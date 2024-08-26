package cz.cvut.fit.kvasvojt.sinis.modules.election.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.OfflineVotes;
import org.springframework.stereotype.Repository;

@Repository
public interface OfflineVotesRepository extends RecordableDeleteEntityJpaRepository<OfflineVotes, Long> {

    Iterable<OfflineVotes> findByCandidateIdAndDeletedAtIsNull(Long candidateId);

    Iterable<OfflineVotes> findByCandidateId(Long candidateId);

    boolean existsByCandidateIdAndDeletedAtIsNull(Long idCandidate);
}
