package cz.cvut.fit.kvasvojt.sinis.printer.repository;

import cz.cvut.fit.kvasvojt.sinis.printer.domain.Print;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PrintRepository extends JpaRepository<Print, Long> {


    @Query("SELECT e FROM Print e WHERE  " +
            " e.transaction.member.idMember = :memberId "
    )
    Iterable<Print> findByMemberId(Long memberId);

    @Query("SELECT e FROM Print e WHERE  " +
            " e.transaction.member.idMember = :memberId " +
            "AND e.transaction.deletedAt IS  NULL AND e.transaction.deletedBy IS NULL " +
            "AND e.transaction.deletedComment IS  NULL   "
    )
    Iterable<Print> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
