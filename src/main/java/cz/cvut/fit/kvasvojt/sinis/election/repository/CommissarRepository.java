package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Commissar;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CommissarRepository extends CreatedDeletedAndMemberJpaRepository<Commissar, Long> {

    Iterable<Commissar> findByElectionIdAndDeletedAtIsNull(Long electionsId);

    Iterable<Commissar> findByElectionId(Long electionsId);

    @Query("SELECT COUNT(c) > 0 FROM Commissar c WHERE  " +
            " c.member = :member " +
            " AND c.election = :election " +
            " AND c.deletedAt IS NULL "
    )
    boolean existsValid(Election election, Member member);

    @Query("SELECT COUNT(c) > 0 FROM Commissar c WHERE  " +
            " c.member = :member " +
            " AND c.election = :election  " +
            " AND c.deletedAt IS NULL "
    )
    boolean existsCommissar(Election election, Member member);
}
