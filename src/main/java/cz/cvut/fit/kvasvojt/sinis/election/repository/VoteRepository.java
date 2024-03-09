package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Vote;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.DormitoryEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long> {
    Iterable<Vote> findByElectionId(Long electionsId);


    @Query(value = "SELECT COUNT(v) > 0 FROM Vote v WHERE  " +
            "  v.election = :election " +
            " AND v.member = :member "
    )
    boolean memberAlreadyVoted(Election election, Member member);


    @Query(value = "SELECT COUNT(m) > 0 FROM   Member m " +


            "JOIN RoomAccommodation ra ON ra.member = m " +
            "JOIN Room r ON r = ra.room " +
            "WHERE " +

            "ra.deletedAt IS NULL " +
            "AND m.deletionRequestAt IS NULL " +

            "AND   r.dormitory = :livesIn " +


            "AND m.identityCheck = true  " +
            "AND m.deletionRequestAt IS NULL  " +

            " AND m = :member "
    )
    boolean canMemberVote(
                          @Param("member") Member member,
                          @Param("livesIn") DormitoryEnum livesIn);

    @Query(value = "SELECT COUNT(m) > 0 FROM Member m " +

            "WHERE m.identityCheck = true  " +
            "AND m.deletionRequestAt IS NULL  " +

            " AND m = :member "
    )
    boolean isValidVoter(Member member);
}
