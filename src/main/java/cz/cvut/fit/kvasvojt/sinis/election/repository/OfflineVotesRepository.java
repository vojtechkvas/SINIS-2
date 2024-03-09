package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.election.domain.OfflineVotes;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OfflineVotesRepository extends MyInterfaceDeleteJpaRepository<OfflineVotes, Long> {

    Iterable<OfflineVotes> findByCandidateIdAndDeletedAtIsNull(Long candidateId);

    Iterable<OfflineVotes> findByCandidateId(Long candidateId);

    boolean existsByCandidateIdAndDeletedAtIsNull(Long idCandidate);
}
