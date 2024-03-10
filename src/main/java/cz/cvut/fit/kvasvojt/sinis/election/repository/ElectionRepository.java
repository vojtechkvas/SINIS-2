package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ElectionRepository extends MyInterfaceDeleteJpaRepository<Election, Long> {

    @Query("SELECT new  cz.cvut.fit.kvasvojt.sinis.election.repository.CandidateResult( " +
            "c.member, " +
            "c.file, " +
            "c.onlineVoteCounter, " +
            "ov.voteCounter,  " +
            "CASE WHEN (c.onlineVoteCounter + ov.voteCounter) >= (e.votersCount * et.minPercentage/100.0) THEN true ELSE false END, " +
            " ((COALESCE(c.onlineVoteCounter, 0) + COALESCE(ov.voteCounter, 0) )  / (e.votersCount / 100.0)), " +
            "ov.priorityForResultOrder" +
            ") " +
            "FROM Election e " +
            "JOIN Candidate c ON c.election = e " +
            "JOIN OfflineVotes ov ON ov.candidate = c " +
            "JOIN e.electionType et " +
            "WHERE e.idElection = :electionId " +
            "AND e.deletedAt IS NULL " +
            "AND c.deletedAt IS NULL " +
            "AND ov.deletedAt IS NULL " +
            "ORDER BY (c.onlineVoteCounter + ov.voteCounter) DESC, ov.priorityForResultOrder"
    )
    Iterable<CandidateResult> findCandidateResultByElectionId(Long electionId);


    @Query("SELECT " +
            "((COALESCE(SUM(c.onlineVoteCounter), 0) + COALESCE(SUM(ov.voteCounter), 0) ) !=  COALESCE(COUNT(v), 0)) " +

            "FROM Election e " +
            "JOIN Candidate c ON c.election.idElection = e.idElection " +
            "JOIN OfflineVotes ov ON c.idCandidate = ov.candidate.idCandidate " +
            "JOIN Vote v ON v.election.idElection = e.idElection " +
            "WHERE e.idElection = :electionId " +
            "AND e.deletedAt IS NULL " +
            "AND c.deletedAt IS NULL " +
            "AND ov.deletedAt IS NULL " +
            "GROUP BY v.idVote"

    )
    boolean isElectionFraudPresent(Long electionId);
}
