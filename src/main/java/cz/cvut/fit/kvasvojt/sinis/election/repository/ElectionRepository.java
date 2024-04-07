package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ElectionRepository extends RecordableDeleteEntityJpaRepository<Election, Long> {

    @Query("SELECT new  cz.cvut.fit.kvasvojt.sinis.election.repository.CandidateResult( " +
            "c.member, " +
            "c.onlineVoteCounter, " +
            //   "ov.voteCounter,  " +
            "COALESCE(ov.voteCounter, 0)   ,  " +
            "CASE WHEN (c.onlineVoteCounter + COALESCE(ov.voteCounter, 0)) >= (e.votersCount * et.minPercentage/100.0) THEN true ELSE false END, " +
            " ((COALESCE(c.onlineVoteCounter, 0) + COALESCE(ov.voteCounter, 0) )  / (e.votersCount / 100.0)), " +
            "ov.priorityForResultOrder" +
            ") " +
            "FROM Election e " +
            "JOIN Candidate c ON c.election = e " +
            "LEFT JOIN OfflineVotes ov ON ov.candidate = c " +
            "JOIN e.electionType et " +
            "WHERE e.idElection = :electionId " +
            "AND e.deletedAt IS NULL " +
            "AND c.deletedAt IS NULL " +
            "AND ov.deletedAt IS NULL " +
            "ORDER BY (c.onlineVoteCounter +  COALESCE(ov.voteCounter, 0)  ) DESC, ov.priorityForResultOrder"
    )
    Iterable<CandidateResult> findCandidateResultByElectionId(Long electionId);


    @Query("SELECT " +
            "(SELECT COALESCE(SUM(c.onlineVoteCounter), 0) " +
            "FROM Election e JOIN Candidate c ON c.election.idElection = e.idElection " +
            "WHERE e.idElection = :electionId AND c.deletedAt IS NULL)" +

            " + " +

            "(SELECT COALESCE(SUM(ov.voteCounter), 0) " +
            "FROM Election e JOIN Candidate c ON c.election.idElection = e.idElection " +
            "JOIN OfflineVotes ov ON c.idCandidate = ov.candidate.idCandidate " +
            "WHERE e.idElection = :electionId AND c.deletedAt IS NULL AND ov.deletedAt IS NULL) " +

            " < " +

            "(SELECT COALESCE(COUNT(v), 0) " +
            "FROM Election e JOIN Vote v ON v.election.idElection = e.idElection " +
            "WHERE e.idElection = :electionId)" +

            " AND " +

            "(SELECT COALESCE(MAX(c.onlineVoteCounter), 0) " +
            "FROM Election e JOIN Candidate c ON c.election.idElection = e.idElection " +
            "WHERE e.idElection = :electionId AND c.deletedAt IS NULL) " +

            " < " +

            "(SELECT COALESCE(COUNT(v), 0) " +
            "FROM Election e JOIN Vote v ON v.election.idElection = e.idElection " +
            "WHERE e.idElection = :electionId AND v.isOnline = true )" +

            " AND " +


            "(SELECT COALESCE(MAX(ov.voteCounter), 0) " +
            "FROM Election e JOIN Candidate c ON c.election.idElection = e.idElection " +
            "JOIN OfflineVotes ov ON c.idCandidate = ov.candidate.idCandidate " +
            "WHERE e.idElection = :electionId AND c.deletedAt IS NULL AND ov.deletedAt IS NULL) " +


            " < " +

            "(SELECT COALESCE(COUNT(v), 0) " +
            "FROM Election e JOIN Vote v ON v.election.idElection = e.idElection " +
            "WHERE e.idElection = :electionId AND v.isOnline = false )"


    )
    boolean isElectionFraudPresent(Long electionId);





/*
    @Query("( " +
            "SELECT COUNT(c)  " +
            "FROM Election e " +
            "JOIN Candidate c ON c.election = e " +
            "JOIN OfflineVotes ov ON c = ov.candidate " +
            "WHERE e = :election " +
            "AND c.deletedAt IS NULL " +
            "AND ov.deletedAt IS NULL " +
            ")" +
            " <> " +

            "(" +
            "SELECT COUNT(c2) " +
            "FROM Election e2 " +
            "JOIN Candidate c2 ON c2.election = e2 " +
            "WHERE e2 = :election " +
            "AND c2.deletedAt IS NULL " +
            " )"

    )

    boolean existsCandidateWithoutOfflineVotes(Election election);
    */

    @Query("SELECT CASE WHEN (" +
            "SELECT COUNT(c) " +
            "FROM Election e " +
            "JOIN Candidate c ON c.election = e " +
            "JOIN OfflineVotes ov ON c = ov.candidate " +
            "WHERE e = :election " +
            "AND c.deletedAt IS NULL " +
            "AND ov.deletedAt IS NULL) " +
            " <> " +
            "(SELECT COUNT(c2) " +
            "FROM Election e2 " +
            "JOIN Candidate c2 ON c2.election = e2 " +
            "WHERE e2 = :election " +
            "AND c2.deletedAt IS NULL) " +
            "THEN true ELSE false END " +
            "FROM Election e")
    boolean existsCandidateWithoutOfflineVotes(@Param("election") Election election);

}
