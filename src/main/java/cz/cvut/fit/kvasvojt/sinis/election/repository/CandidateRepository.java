package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidateRepository extends MyInterfaceDeleteJpaRepository<Candidate, Long> {

    List<Candidate> findByMemberId(Long memberId);


    boolean existsByMemberIdAndElectionIdAndCreatedAtIsNull(Long idMember, Long idElection);

    Iterable<Candidate> findByElectionIdAndDeletedAtIsNull(Long electionId);

    Iterable<Candidate> findByElectionId(Long electionId);

    @Query("SELECT COUNT(c) > 0 FROM Candidate c WHERE  " +
            " c.member = :member " +
            " AND c.election = :election " +
            " AND c.deletedAt IS NULL "
    )
    boolean existsValid(Election election, Member member);
}
