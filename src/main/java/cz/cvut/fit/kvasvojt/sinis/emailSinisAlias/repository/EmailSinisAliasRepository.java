package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmailSinisAliasRepository extends CreatedDeletedAndMemberJpaRepository<EmailSinisAlias, Long> {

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
