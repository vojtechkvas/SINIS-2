package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.RoleAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.RoleAssignmentExistsException;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.*;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.exception.NumberOfStuffAssigmentExceededMaximum;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
public class RoleAssignmentController extends AbstractDeleteController<RoleAssignment, RoleAssignmentGetDto, RoleAssignmentPostDto> {

    private final RoleAssignmentService roleAssignmentService;
    private final MemberService memberService;

    RoleAssignmentController(RoleAssignmentService roleAssignmentService, MemberService memberService, ModelMapper modelMapper) {
        super(modelMapper);
        this.roleAssignmentService = roleAssignmentService;
        this.memberService = memberService;
    }


    @GetMapping("/members/{memberId}/role-assignments")
    @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    List<RoleAssignmentGetDto> getAll(@PathVariable Long memberId) {
        return convertManyToDTO(roleAssignmentService.readByMemberId(memberId));
    }


    @PostMapping("/members/{memberId}/role-assignments")
    // @PreAuthorize("hasRole('ROLE_GOD_ADMIN')")

    public ResponseEntity<?> create(@RequestBody @Validated RoleAssignmentPostDto roleAssignmentPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }

        RoleAssignment newRoleAssignment;
        try {
            newRoleAssignment = this.roleAssignmentService.create( loginMember,  roleAssignmentPostDto, memberOptional.get());
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>("Role with name " + roleAssignmentPostDto.getRole() + " not found in database.", HttpStatus.CONFLICT);
        }
        /*catch (RoleAssignmentExistsException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
*/
        return new ResponseEntity<>(convertToDto(newRoleAssignment), HttpStatus.CREATED);

    }




    @Override
    @PatchMapping("/role-assignments/{roleAssignmentsId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long roleAssignmentsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, roleAssignmentsId, loginMember);
    }

    @Override
    protected AbstractDeleteService<RoleAssignment> getService() {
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
