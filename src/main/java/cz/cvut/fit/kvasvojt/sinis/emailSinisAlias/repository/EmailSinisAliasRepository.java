package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.EmailSinisAlias;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmailSinisAliasRepository extends CreatedDeletedAndMemberJpaRepository<EmailSinisAlias, Long> {

    @Query("SELECT COUNT(e) > 0 FROM EmailSinisAlias e WHERE  " +
            " e.email = :email " +
            "AND e.deletedAt IS NULL "
    )
    boolean existsByEmail(String email);
}
