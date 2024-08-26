package cz.cvut.fit.kvasvojt.sinis.modules.member.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.RoleAssignment;
import org.springframework.stereotype.Repository;


@Repository
public interface RoleAssignmentRepository extends MemberRecordJpaRepository<RoleAssignment, Long> {
    boolean existsByMemberIdAndRoleIdAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(Long idMember, Long roleId);
}
