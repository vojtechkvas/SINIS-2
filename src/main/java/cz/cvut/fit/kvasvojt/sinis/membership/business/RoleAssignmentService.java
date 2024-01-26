package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.RoleAssignmentExistsException;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.RoleAssignmentRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoleAssignmentService extends CrudServiceImpl<RoleAssignment> {
    private RoleAssignmentRepository roleAssignmentRepository;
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


    public RoleAssignment create(Member member, String createdComment, String roleType) {

        Role role = this.roleService.readByType(roleType).orElseThrow(
                () -> new IllegalArgumentException(roleType + " does not exist in the database.")
        );

        System.out.println(

                this.roleAssignmentRepository.existsByMemberIdAndRoleIdAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(member.getId(), role.getId())

        );

        if (this.roleAssignmentRepository.existsByMemberIdAndRoleIdAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(member.getId(), role.getId())
        ) {
            throw new RoleAssignmentExistsException();
        }
        System.out.println(

                "ererere"
        );

        Member createdByMember = (Member) this.memberService.getById(2L).orElseThrow(
                () -> new IllegalArgumentException("Member with ID 2 does not exist in the database.")
        );



        RoleAssignment roleAssignment = new RoleAssignment(member,
                createdComment, role, createdByMember
        );

        System.out.println(

                "ererere ttttttttttttt"
        );

        create(roleAssignment);


        System.out.println(

                "ererere qqqqqqqqqqqqqq"
        );

        return roleAssignment;


    }
}
