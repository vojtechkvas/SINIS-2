package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Commissar;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CommissarRepository extends MyInterfaceDeleteJpaRepository<Commissar, Long> {
    List<Commissar> findByMemberId(Long memberId);

    @Query("SELECT e FROM Commissar e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<Commissar> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM Commissar e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<Commissar> findByMemberIdNotDeleted(Long memberId);

    Iterable<Commissar> findByElectionIdAndDeletedAtIsNull(Long electionsId);

    Iterable<Commissar> findByElectionId(Long electionsId);

  //  boolean existsByMemberIdAndElectionIdAndCreatedAtIsNull(Long idMember, Long idElection);


    @Query("SELECT COUNT(c) > 0 FROM Commissar c WHERE  " +
            " c.member = :member " +
            " AND c.election = :election " +
            " AND c.deletedAt IS NULL "
    )
    boolean existsValid(Election election, Member member);
}
