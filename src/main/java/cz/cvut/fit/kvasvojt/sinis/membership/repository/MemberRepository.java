package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    @Query("SELECT e FROM Member e WHERE e.activeEmail = :email " +
            "AND e.deletionRequestAt IS NULL " +
            "AND e.deletionRequestComment IS NULL AND e.willBeDeleteAt IS NULL ")
    Optional<Member> findValidMemberByActiveEmail(String email);


    @Query("SELECT e FROM Member e WHERE  " +
            " e.deletionRequestAt IS NOT NULL  " +
            "AND e.deletionRequestComment IS NOT NULL AND e.willBeDeleteAt IS NOT NULL " +
            "AND e.willBeDeleteAt < CURRENT_TIMESTAMP")
    Iterable<Member> findMembersToDelete();

    boolean existsByActiveEmail(String email);

    @Query("SELECT e FROM Member e WHERE  " +
            " e.identityCheck = :isIdentityCheck " +
            "AND e.deletionRequestAt IS NOT NULL  " +
            "AND e.deletionRequestComment IS NOT NULL AND e.willBeDeleteAt IS NOT NULL "
    )
    Iterable<Member> findAllMembersIdentityCheckAndDeleted(boolean isIdentityCheck);

    @Query("SELECT e FROM Member e WHERE  " +
            " e.identityCheck = :isIdentityCheck " +
            "AND e.deletionRequestAt IS  NULL  " +
            "AND e.deletionRequestComment IS  NULL AND e.willBeDeleteAt IS NULL "
    )
    Iterable<Member> findAllMembersIdentityCheckAndNotDeleted(boolean isIdentityCheck);

    Optional<Member> findByIdAndDeletionRequestAtIsNull(Long memberId);



    @Query("SELECT e FROM Member e WHERE  " +
            "e.idMember = :memberId " +
            "AND e.identityCheck = true " +
            "AND e.deletionRequestAt IS NULL  " +
            "AND e.deletionRequestComment IS NULL " +
            "AND e.willBeDeleteAt IS NULL "
    )
    Optional<Member> findValidAndCheckMemberById(Long memberId);
}
