package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.business.RoleAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.member.business.RoleService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.member.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.member.dto.RoleAssignmentCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.dto.RoleAssignmentResponseDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.DeletedCreateDto;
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
    private final RoleService roleService;

    RoleAssignmentController(RoleAssignmentService roleAssignmentService, MemberService memberService, ModelMapper modelMapper, RoleService roleService) {
        super(modelMapper, memberService);
        this.roleAssignmentService = roleAssignmentService;
        this.roleService = roleService;
    }

    @Override
    @GetMapping("/members/{idMember}/role-assignments")
    @PreAuthorize("hasRole('ROLE_CHAIR_MAN') or hasRole('ROLE_HEAD_OF_NET_ADMINS') or (hasRole('ROLE_HEAD_OF_GYM_ADMINS') and #idMember == authentication.principal.getIdMember())")
    public Iterable<RoleAssignmentResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(idMember, isNotDeleted);
    }


    //    @PreAuthorize("hasRole(#role.name())")
//    @PreAuthorize("hasRole(#role.name())")
    // @PreAuthorize("@yourAuthorizationService.canCreateMember(#newMemberDto, principal)")
    //
    @PostMapping("/role-assignments")
    @PreAuthorize("hasRole('ROLE_CHAIR_MAN') or hasRole('ROLE_HEAD_OF_NET_ADMINS') or hasRole('ROLE_HEAD_OF_GYM_ADMINS')")
    public ResponseEntity<?> create(@RequestBody @Validated RoleAssignmentCreateDto roleAssignmentCreateDto, @AuthenticationPrincipal Member loginMember) {

        if (roleAssignmentCreateDto.getRole() == RoleTypeEnum.ROLE_GYM_ADMIN && (loginMember.hasRole(RoleTypeEnum.ROLE_HEAD_OF_NET_ADMINS))) {

        }

        RoleAssignment newRoleAssignment = convertToEntity(roleAssignmentCreateDto, loginMember);
        newRoleAssignment = this.roleAssignmentService.create(newRoleAssignment);

        return new ResponseEntity<>(convertToDto(newRoleAssignment), HttpStatus.CREATED);

    }


    @Override
    @PatchMapping("/role-assignments/{roleAssignmentsId}")
    @PreAuthorize("hasRole('ROLE_CHAIR_MAN') or (hasRole('ROLE_MEMBER') and #idMember == authentication.principal.getIdMember())")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long roleAssignmentsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, roleAssignmentsId, loginMember);
    }


    protected RoleAssignment convertToEntity(RoleAssignmentCreateDto roleAssignmentCreateDto, Member loginMember) {

        Role role = this.roleService.getByType(roleAssignmentCreateDto.getRole());

        RoleAssignment newRoleAssignment = super.convertToEntity(roleAssignmentCreateDto, loginMember);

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
