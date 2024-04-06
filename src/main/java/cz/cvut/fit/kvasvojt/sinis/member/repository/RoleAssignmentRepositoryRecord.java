package cz.cvut.fit.kvasvojt.sinis.member.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.RoleAssignment;
import org.springframework.stereotype.Repository;


@Repository
public interface RoleAssignmentRepositoryRecord extends MemberRecordJpaRepository<RoleAssignment, Long> {
    boolean existsByMemberIdAndRoleIdAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(Long idMember, Long roleId);
}
