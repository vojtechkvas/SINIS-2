package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface RoleAssignmentRepository extends CreatedDeletedJpaRepository<RoleAssignment, Long> {
    Iterable<RoleAssignment> findByMemberId(Long memberId);

    boolean existsByMemberIdAndRoleIdAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(Long memberId, Long roleId);

    Iterable<RoleAssignment> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
