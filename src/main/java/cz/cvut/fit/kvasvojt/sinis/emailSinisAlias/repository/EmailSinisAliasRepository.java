package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.repository;

import cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.EmailSinisAlias;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmailSinisAliasRepository extends MyInterfaceDeleteJpaRepository<EmailSinisAlias, Long> {

    List<EmailSinisAlias> findByMemberId(Long memberId);


    @Query("SELECT COUNT(e) > 0 FROM EmailSinisAlias e WHERE  " +
            " e.email = :email " +
            "AND e.deletedAt IS NULL "
    )
    boolean existsByEmail(String email);

    Iterable<EmailSinisAlias> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
