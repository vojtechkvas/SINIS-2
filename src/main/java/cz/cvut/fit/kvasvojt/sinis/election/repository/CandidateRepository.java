package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidateRepository extends MyInterfaceDeleteJpaRepository<Candidate, Long> {

    List<Candidate> findByMemberId(Long memberId);


    boolean existsByMemberIdAndElectionId(Long idMember, Long idElection);

    Iterable<Candidate> findByElectionIdAndDeletedAtIsNull(Long electionId);

    Iterable<Candidate> findByElectionId(Long electionId);
}
