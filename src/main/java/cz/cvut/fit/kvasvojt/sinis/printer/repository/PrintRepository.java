package cz.cvut.fit.kvasvojt.sinis.printer.repository;

import cz.cvut.fit.kvasvojt.sinis.printer.domain.Print;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PrintRepository extends JpaRepository<Print, Long> {


    @Query("SELECT e FROM Print e WHERE  " +
            " e.transaction.member.idMember = :idMember "
    )
    Iterable<Print> findByMemberId(Long idMember);

    @Query("SELECT e FROM Print e WHERE  " +
            " e.transaction.member.idMember = :idMember " +
            "AND e.transaction.deletedAt IS  NULL  " +
            "   "
    )
    Iterable<Print> findByMemberIdAndDeletedAtIsNull(Long idMember);
}
