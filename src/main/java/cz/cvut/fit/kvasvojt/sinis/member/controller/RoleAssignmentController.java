package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.business.RoleAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.member.business.RoleService;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.RoleAssignmentResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.RoleAssignmentCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.member.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class RoleAssignmentController extends AbstractDeleteAndMemberController<RoleAssignment, RoleAssignmentResponseDto, RoleAssignmentCreateDto> {

    private final RoleAssignmentService roleAssignmentService;
    private final MemberService memberService;
    private final RoleService roleService;

    RoleAssignmentController(RoleAssignmentService roleAssignmentService, MemberService memberService, ModelMapper modelMapper, RoleService roleService) {
        super(modelMapper);
        this.roleAssignmentService = roleAssignmentService;
        this.memberService = memberService;
        this.roleService = roleService;
    }

    @Override
    @GetMapping("/members/{memberId}/role-assignments")
    @PreAuthorize("hasRole('ROLE_CHAIR_MAN') or hasRole('ROLE_HEAD_OF_NET_ADMINS') or (hasRole('ROLE_HEAD_OF_GYM_ADMINS') and #memberId == authentication.principal.getIdMember())")
    public Iterable<RoleAssignmentResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(memberId, isNotDeleted);
    }


    //    @PreAuthorize("hasRole(#role.name())")
//    @PreAuthorize("hasRole(#role.name())")
    // @PreAuthorize("@yourAuthorizationService.canCreateMember(#newMemberDto, principal)")
    //
    @PostMapping("/members/{memberId}/role-assignments")
    @PreAuthorize("hasRole('ROLE_CHAIR_MAN') or hasRole('ROLE_HEAD_OF_NET_ADMINS') or hasRole('ROLE_HEAD_OF_GYM_ADMINS')")
    public ResponseEntity<?> create(@RequestBody @Validated RoleAssignmentCreateDto roleAssignmentCreateDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        if (roleAssignmentCreateDto.getRole() == RoleTypeEnum.ROLE_GYM_ADMIN && (loginMember.hasRole(RoleTypeEnum.ROLE_HEAD_OF_NET_ADMINS))) {

        }

        RoleAssignment newRoleAssignment = convertToEntity(roleAssignmentCreateDto, loginMember, memberId);
        newRoleAssignment = this.roleAssignmentService.create(newRoleAssignment);

        return new ResponseEntity<>(convertToDto(newRoleAssignment), HttpStatus.CREATED);

    }


    @Override
    @PatchMapping("/role-assignments/{roleAssignmentsId}")
    @PreAuthorize("hasRole('ROLE_CHAIR_MAN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long roleAssignmentsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, roleAssignmentsId, loginMember);
    }


    protected RoleAssignment convertToEntity(RoleAssignmentCreateDto roleAssignmentCreateDto, Member loginMember, Long memberId) {

        Member member = this.memberService.getEntityById(memberId);
        Role role = this.roleService.getByType(roleAssignmentCreateDto.getRole());

        RoleAssignment newRoleAssignment = convertToEntity(roleAssignmentCreateDto);
        newRoleAssignment.setCreatedBy(loginMember);
        newRoleAssignment.setMember(member);
        newRoleAssignment.setRole(role);

        return newRoleAssignment;
    }

    @Override
    protected AbstractDeletedAndMemberService<RoleAssignment> getService() {
        return roleAssignmentService;
    }

    @Override
    protected Class<RoleAssignment> getEntityClass() {
        return RoleAssignment.class;
    }

    @Override
    protected Class<RoleAssignmentResponseDto> getDtoClass() {
        return RoleAssignmentResponseDto.class;
    }
}
