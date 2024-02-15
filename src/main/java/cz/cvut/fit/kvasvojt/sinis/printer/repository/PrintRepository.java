package cz.cvut.fit.kvasvojt.sinis.printer.repository;

import cz.cvut.fit.kvasvojt.sinis.printer.domain.Print;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrintRepository extends JpaRepository<Print, Long> {

    @Query("SELECT e FROM Print e WHERE  " +
            " e.transaction.member.idMember = :memberId " +
            "AND e.transaction.deletedAt IS NOT NULL AND e.transaction.deletedBy IS NOT NULL " +
            "AND e.transaction.deletedComment IS NOT NULL   "

    )
    List<Print> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM Print e WHERE  " +
            " e.transaction.member.idMember = :memberId " +
            "AND e.transaction.deletedAt IS  NULL AND e.transaction.deletedBy IS NULL " +
            "AND e.transaction.deletedComment IS  NULL   "
    )
    List<Print> findByMemberIdNotDeleted(Long memberId);

}
