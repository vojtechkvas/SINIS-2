package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.member.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.member.repository.RoleAssignmentRepository;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleAssignmentService extends AbstractDeletedAndMemberService<RoleAssignment> {
    private final RoleAssignmentRepository roleAssignmentRepository;

    public RoleAssignmentService(RoleAssignmentRepository roleAssignmentRepository) {
        this.roleAssignmentRepository = roleAssignmentRepository;

    }

    @Override
    protected CreatedDeletedAndMemberJpaRepository<RoleAssignment, Long> getRepository() {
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
