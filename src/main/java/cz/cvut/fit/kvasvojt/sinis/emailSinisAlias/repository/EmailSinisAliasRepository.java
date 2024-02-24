package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.repository;

import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmailSinisAliasRepository extends MyInterfaceDeleteJpaRepository<EmailSinisAlias, Long> {
    @Query("SELECT e FROM EmailSinisAlias e WHERE  " +
            " e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL "

    )
    List<EmailSinisAlias> findDeleted();

    @Query("SELECT e FROM EmailSinisAlias e WHERE  " +
            " e.deletedAt IS NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS NULL "
    )
    List<EmailSinisAlias> findNotDeleted();

    List<EmailSinisAlias> findByMemberId(Long memberId);

    @Query("SELECT e FROM EmailSinisAlias e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<EmailSinisAlias> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM EmailSinisAlias e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<EmailSinisAlias> findByMemberIdNotDeleted(Long memberId);

    @Query("SELECT COUNT(e) > 0 FROM EmailSinisAlias e WHERE  " +
            " e.email = :email " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
  boolean  existsByEmail(String email);

    Iterable<EmailSinisAlias> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
