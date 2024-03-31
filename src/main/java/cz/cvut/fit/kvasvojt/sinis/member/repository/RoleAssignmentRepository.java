package cz.cvut.fit.kvasvojt.sinis.member.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.RoleAssignment;
import org.springframework.stereotype.Repository;


@Repository
public interface RoleAssignmentRepository extends CreatedDeletedAndMemberJpaRepository<RoleAssignment, Long> {
    boolean existsByMemberIdAndRoleIdAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(Long idMember, Long roleId);
}
