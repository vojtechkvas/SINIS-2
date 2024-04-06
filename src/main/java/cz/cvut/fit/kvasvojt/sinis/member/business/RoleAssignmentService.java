package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.member.repository.RoleAssignmentRepositoryRecord;
import org.springframework.stereotype.Service;

@Service
public class RoleAssignmentService extends AbstractMemberService<RoleAssignment> {
    private final RoleAssignmentRepositoryRecord roleAssignmentRepository;

    public RoleAssignmentService(RoleAssignmentRepositoryRecord roleAssignmentRepository) {
        this.roleAssignmentRepository = roleAssignmentRepository;

    }

    @Override
    protected MemberRecordJpaRepository<RoleAssignment, Long> getRepository() {
        return this.roleAssignmentRepository;
    }

    @Override
    public RoleAssignment create(RoleAssignment e) {

        if (this.roleAssignmentRepository.existsByMemberIdAndRoleIdAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(e.getMember().getId(), e.getRole().getId())) {
            throw new EntityAlreadyAssignedException("Member already owns this role.");
        }

        return super.create(e);
    }
}
