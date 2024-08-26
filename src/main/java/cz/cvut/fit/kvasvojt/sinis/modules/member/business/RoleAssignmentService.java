package cz.cvut.fit.kvasvojt.sinis.modules.member.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.modules.member.repository.RoleAssignmentRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleAssignmentService extends AbstractMemberService<RoleAssignment> {
    private final RoleAssignmentRepository roleAssignmentRepository;

    public RoleAssignmentService(RoleAssignmentRepository roleAssignmentRepository) {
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
