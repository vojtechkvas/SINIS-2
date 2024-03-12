package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.RoleAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.RoleService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.RoleAssignmentGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.RoleAssignmentPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RoleAssignmentController extends AbstractDeleteController<RoleAssignment, RoleAssignmentGetDto, RoleAssignmentPostDto> {

    private final RoleAssignmentService roleAssignmentService;
    private final MemberService memberService;
    private final RoleService roleService;

    RoleAssignmentController(RoleAssignmentService roleAssignmentService, MemberService memberService, ModelMapper modelMapper, RoleService roleService) {
        super(modelMapper);
        this.roleAssignmentService = roleAssignmentService;
        this.memberService = memberService;
        this.roleService = roleService;
    }


    @GetMapping("/members/{memberId}/role-assignments")
    @PreAuthorize("hasRole('ROLE_CHAIR_MAN') or hasRole('ROLE_HEAD_OF_NET_ADMINS') or (hasRole('ROLE_HEAD_OF_GYM_ADMINS') and #memberId == authentication.principal.getIdMember())")
    Iterable<RoleAssignmentGetDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(roleAssignmentService.getByMemberId(memberId, isNotDeleted));
    }


    //    @PreAuthorize("hasRole(#role.name())")
//    @PreAuthorize("hasRole(#role.name())")
    // @PreAuthorize("@yourAuthorizationService.canCreateMember(#newMemberDto, principal)")
    //
    @PostMapping("/members/{memberId}/role-assignments")
    @PreAuthorize("hasRole('ROLE_CHAIR_MAN') or hasRole('ROLE_HEAD_OF_NET_ADMINS') or hasRole('ROLE_HEAD_OF_GYM_ADMINS')")
    public ResponseEntity<?> create(@RequestBody @Validated RoleAssignmentPostDto roleAssignmentPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        if ( roleAssignmentPostDto.getRole() == RoleTypeEnum.ROLE_GYM_ADMIN &&  (loginMember.hasRole(RoleTypeEnum.ROLE_HEAD_OF_NET_ADMINS )) ){

        }

        RoleAssignment newRoleAssignment = convertToEntity(roleAssignmentPostDto, loginMember, memberId);
        newRoleAssignment = this.roleAssignmentService.create(newRoleAssignment);

        return new ResponseEntity<>(convertToDto(newRoleAssignment), HttpStatus.CREATED);

    }


    @Override
    @PatchMapping("/role-assignments/{roleAssignmentsId}")
    @PreAuthorize("hasRole('ROLE_CHAIR_MAN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long roleAssignmentsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, roleAssignmentsId, loginMember);
    }


    protected RoleAssignment convertToEntity(RoleAssignmentPostDto roleAssignmentPostDto, Member loginMember, Long memberId) {

        Member member = this.memberService.getEntityById(memberId);
        Role role = this.roleService.getByType(roleAssignmentPostDto.getRole());

        RoleAssignment newRoleAssignment = convertToEntity(roleAssignmentPostDto);
        newRoleAssignment.setCreatedBy(loginMember);
        newRoleAssignment.setMember(member);
        newRoleAssignment.setRole(role);

        return newRoleAssignment;
    }

    @Override
    protected AbstractDeletedService<RoleAssignment> getService() {
        return roleAssignmentService;
    }

    @Override
    protected Class<RoleAssignment> getEntityClass() {
        return RoleAssignment.class;
    }

    @Override
    protected Class<RoleAssignmentGetDto> getDtoClass() {
        return RoleAssignmentGetDto.class;
    }
}
