package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.RoleAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.RoleAssignmentExistsException;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.*;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Address;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.BlockMembership;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

@RestController
public class RoleAssignmentController extends AbstractController<RoleAssignment, RoleAssignmentGetDto, RoleAssignmentPostDto> {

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

    public ResponseEntity<?> create(@RequestBody RoleAssignmentPostDto roleAssignmentPostDto, @PathVariable Long memberId) {

        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }
        RoleTypeEnum roleEnum;
        try {
            roleEnum = RoleTypeEnum.valueOf(roleAssignmentPostDto.getRole());
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>("Role with name " + roleAssignmentPostDto.getRole() + "does not exist.", HttpStatus.CONFLICT);

        }
        RoleAssignment newRoleAssignment;
        try {
            System.out.println("ffffffffffffffffffff 1111111111111111111111111");
            newRoleAssignment = this.roleAssignmentService.create(memberOptional.get(), roleAssignmentPostDto.getCreatedComment(), roleEnum);
            System.out.println("ffffffffffffffffffff");
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>("Role with name " + roleAssignmentPostDto.getRole() + " not found in database.", HttpStatus.CONFLICT);
        } catch (RoleAssignmentExistsException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }

        return new ResponseEntity<RoleAssignmentGetDto>(convertToDto(newRoleAssignment), HttpStatus.CREATED);

    }

    @PatchMapping("/role-assignments/{roleAssignmentsId}")
    public ResponseEntity<?> create(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long roleAssignmentsId, @AuthenticationPrincipal Member loginMember) {
        Optional<RoleAssignment> roleAssignmentsOptional = this.roleAssignmentService.getById(roleAssignmentsId);

        if (roleAssignmentsOptional.isEmpty()) {
            return new ResponseEntity<>("Block membership not found with ID: " + roleAssignmentsId, HttpStatus.NOT_FOUND);
        }

        RoleAssignment updateRoleAssignment = roleAssignmentsOptional.get();
        try {
            updateRoleAssignment = this.roleAssignmentService.delete(loginMember, deletedPostDto.getDeletedComment(), updateRoleAssignment);
        } catch (EntityAlreadyDeletedException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
        }

        return new ResponseEntity<>(convertToDto(updateRoleAssignment), HttpStatus.OK);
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
