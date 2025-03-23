package cz.cvut.fit.kvasvojt.sinis.modules.printer.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Print;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PrintRepository extends IdJpaRepository<Print, Long> {


    @Query("SELECT e FROM Print e WHERE  " +
            " e.transaction.member.idMember = :idMember "
    )
    Iterable<Print> findByMemberId(Long idMember);

    @Query("SELECT e FROM Print e WHERE  " +
            " e.transaction.member.idMember = :idMember " +
            "AND e.transaction.deletedAt IS  NULL  "
    )
    Iterable<Print> findByMemberIdAndDeletedAtIsNull(Long idMember);
}
