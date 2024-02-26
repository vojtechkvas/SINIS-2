package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.printer.repository.TransactionSums;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface ElectionRepository extends MyInterfaceDeleteJpaRepository<Election, Long> {

    /*
    @Query("SELECT new  CandidateResult(" +
            "      c.member, " +
            "        c.file, " +
            "        c.onlineVoteCounter, " +
            "        ov.offlineVoteCounter,  " +
            "          ( c.onlineVoteCounter +   ov.offlineVoteCounter) > e.voterCount * vv.percentage  " +
            "        ( c.onlineVoteCounter +   ov.offlineVoteCounter)  / e.voterCount  *100  " +
            "        ov.priorityForResultOrder  " +

            ") " +
            "FROM Election e " +
            "JOIN Candidate c ON c.election = e " +
            "JOIN OfflineVotes ov ON ov.candidate = c " +
            "JOIN ValidVoters vv ON vv = e.validVoters " +
            "WHERE  " +
            " e.idElection = :electionId " +
            "AND e.deletedAt IS  NULL " +
            "AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   " +

            "AND c.deletedAt IS  NULL " +
            "AND c.deletedBy IS NULL " +
            "AND c.deletedComment IS  NULL   " +


            "AND ov.deletedAt IS  NULL " +
            "AND ov.deletedBy IS NULL " +
            "AND ov.deletedComment IS  NULL  " +
            "ORDER BY    ( c.onlineVoteCounter +   ov.offlineVoteCounter) DESC ,    ov.priorityForResultOrder "
    )
    Iterable<CandidateResult> findCandidateResultByElectionId(Long electionId);
 */

    @Query("SELECT new cz.cvut.fit.kvasvojt.sinis.election.repository.CandidateResult( " +
            "c.idCandidate, " +
            "c.member, " +
            "c.file, " +
            "c.onlineVoteCounter, " +
            "ov.voteCounter,  " +
            "CASE WHEN (c.onlineVoteCounter + ov.voteCounter) > (e.votersCount * vv.minPercentage) THEN true ELSE false END, " +
            "((c.onlineVoteCounter + ov.voteCounter) / e.votersCount * 100.0), " +
            "ov.priorityForResultOrder" +
            ") " +

            "FROM Election e " +
            "JOIN Candidate c ON c.election = e " +
            "JOIN OfflineVotes ov ON ov.candidate = c " +
            "JOIN e.validVoters vv " +
            "WHERE e.idElection = :electionId " +
            "AND e.deletedAt IS NULL " +
            "AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS NULL " +
            "AND c.deletedAt IS NULL " +
            "AND c.deletedBy IS NULL " +
            "AND c.deletedComment IS NULL " +
            "AND ov.deletedAt IS NULL " +
            "AND ov.deletedBy IS NULL " +
            "AND ov.deletedComment IS NULL " +
            "ORDER BY (c.onlineVoteCounter + ov.voteCounter) DESC, ov.priorityForResultOrder"
    )
    Iterable<CandidateResult> findCandidateResultByElectionId(Long electionId);

}

