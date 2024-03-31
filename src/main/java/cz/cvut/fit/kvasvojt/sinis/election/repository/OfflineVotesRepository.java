package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.election.domain.OfflineVotes;
import org.springframework.stereotype.Repository;

@Repository
public interface OfflineVotesRepository extends CreatedDeletedJpaRepository<OfflineVotes, Long> {

    Iterable<OfflineVotes> findByCandidateIdAndDeletedAtIsNull(Long candidateId);

    Iterable<OfflineVotes> findByCandidateId(Long candidateId);

    boolean existsByCandidateIdAndDeletedAtIsNull(Long idCandidate);
}
