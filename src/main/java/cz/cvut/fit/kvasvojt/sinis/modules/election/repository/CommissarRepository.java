package cz.cvut.fit.kvasvojt.sinis.modules.election.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Commissar;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CommissarRepository extends MemberRecordJpaRepository<Commissar, Long> {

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
