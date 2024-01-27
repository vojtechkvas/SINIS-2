package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    Optional<Member> findByActiveMail(String email);
    Optional<Member> findByActiveMailAndDateAgreementEndsIsNullAndDeletionRequestAtIsNullAndDeletionRequestByIsNull(String email);
   // Optional<Member> WWfindByActiveMailAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(String email);

    boolean existsByActiveMail(String email);
}
