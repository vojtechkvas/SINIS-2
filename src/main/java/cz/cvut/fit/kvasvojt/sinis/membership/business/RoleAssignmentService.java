package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.RoleAssignmentExistsException;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.RoleAssignmentPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.RoleAssignmentRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.exception.NumberOfStuffAssigmentExceededMaximum;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleAssignmentService extends AbstractDeleteService<RoleAssignment> {
    private final RoleAssignmentRepository roleAssignmentRepository;
    private final MemberService memberService;
    private final RoleService roleService;

    public RoleAssignmentService(RoleAssignmentRepository roleAssignmentRepository, MemberService memberService, RoleService roleService) {
        this.roleAssignmentRepository = roleAssignmentRepository;
        this.memberService = memberService;
        this.roleService = roleService;
    }

    @Override
    protected JpaRepository<RoleAssignment, Long> getRepository() {
        return this.roleAssignmentRepository;
    }

    public Iterable<RoleAssignment> readByMemberId(Long memberId) {
        return roleAssignmentRepository.findByMemberId(memberId);
    }


    public RoleAssignment create(Member loginMember, RoleAssignmentPostDto roleAssignmentPostDto, Member member) {

        Role role = this.roleService.readByType(roleAssignmentPostDto.getRole()).orElseThrow(
                () -> new IllegalArgumentException(roleAssignmentPostDto.getRole() + " does not exist in the database.")
        );
        RoleAssignment roleAssignment = new RoleAssignment(loginMember, roleAssignmentPostDto.getCreatedComment(), role, member);

        return create(roleAssignment);
    }

    @Override
    public RoleAssignment create(RoleAssignment e) {

        if (this.roleAssignmentRepository.existsByMemberIdAndRoleIdAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(e.getMember().getId(), e.getRole().getId())) {
            throw new RoleAssignmentExistsException();
        }

        return super.create(e);
    }
}
