package cz.cvut.fit.kvasvojt.sinis.modules.emailSinisAlias.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmailSinisAliasRepository extends MemberRecordJpaRepository<EmailSinisAlias, Long> {

    @Query("SELECT COUNT(e) > 0 FROM EmailSinisAlias e WHERE  " +
            " e.email = :email " +
            "AND e.deletedAt IS NULL "
    )
    boolean existsByEmail(String email);

    @Query("SELECT COUNT(e) " +
            "FROM EmailSinisAlias e WHERE  " +
            " e.member = :member " +
            "AND e.deletedAt IS NULL "
    )
    int numberOfActiveEmailSinisAlias(Member member);
}
