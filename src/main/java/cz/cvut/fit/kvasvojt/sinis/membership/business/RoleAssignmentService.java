package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.RoleAssignmentRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleAssignmentService extends AbstractDeleteService<RoleAssignment> {
    private final RoleAssignmentRepository roleAssignmentRepository;

    public RoleAssignmentService(RoleAssignmentRepository roleAssignmentRepository) {
        this.roleAssignmentRepository = roleAssignmentRepository;

    }

    @Override
    protected MyInterfaceDeleteJpaRepository<RoleAssignment, Long> getRepository() {
        return this.roleAssignmentRepository;
    }

    public Iterable<RoleAssignment> getByMemberId(Long memberId) {
        return roleAssignmentRepository.findByMemberId(memberId);
    }


    @Override
    public RoleAssignment create(RoleAssignment e) {

        if (this.roleAssignmentRepository.existsByMemberIdAndRoleIdAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(e.getMember().getId(), e.getRole().getId())) {
            throw new EntityAlreadyAssignedException("Member already owns this role.");
        }

        return super.create(e);
    }

    public Iterable<RoleAssignment> getByMemberId(Long memberId, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return roleAssignmentRepository.findByMemberIdAndDeletedAtIsNull(memberId);
        } else {
            return roleAssignmentRepository.findByMemberId(memberId);
        }
    }
}
