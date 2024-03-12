package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedAndMemberJpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RoleAssignmentRepository extends CreatedDeletedAndMemberJpaRepository<RoleAssignment, Long> {
    boolean existsByMemberIdAndRoleIdAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(Long memberId, Long roleId);
}
