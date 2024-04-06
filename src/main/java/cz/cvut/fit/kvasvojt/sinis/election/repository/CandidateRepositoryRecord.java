package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidateRepositoryRecord extends MemberRecordJpaRepository<Candidate, Long> {

    Iterable<Candidate> findByElectionIdAndDeletedAtIsNull(Long electionId);

    Iterable<Candidate> findByElectionId(Long electionId);

    @Query("SELECT COUNT(c) > 0 FROM Candidate c WHERE  " +
            " c.member = :member " +
            " AND c.election = :election " +
            " AND c.deletedAt IS NULL "
    )
    boolean existsValid(Election election, Member member);
}
