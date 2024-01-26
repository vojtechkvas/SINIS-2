package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.RoleAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.RoleAssignmentExistsException;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.CountryDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.RoleAssignmentGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.RoleAssignmentPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoleAssignment;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

@RestController
public class RoleAssignmentController {


    private final RoleAssignmentService roleAssignmentService;
    private final MemberService memberService;
    private final ModelMapper modelMapper;

    RoleAssignmentController(RoleAssignmentService roleAssignmentService, MemberService memberService, ModelMapper modelMapper) {

        this.roleAssignmentService = roleAssignmentService;
        this.memberService = memberService;
        this.modelMapper = modelMapper;
    }


    @GetMapping("/members/{memberId}/roles")
    List<RoleAssignmentGetDto> getAll(@PathVariable Long memberId) {
        return convertManyToDTO(roleAssignmentService.readByMemberId(memberId));
    }


    @PostMapping("/members/{memberId}/roles")
    public ResponseEntity<?> create(@RequestBody RoleAssignmentPostDto roleAssignmentPostDto, @PathVariable Long memberId) {

        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }

        RoleAssignment newRoleAssignment;
        try {
            System.out.println("ffffffffffffffffffff 1111111111111111111111111");
            newRoleAssignment = this.roleAssignmentService.create(memberOptional.get(), roleAssignmentPostDto.getCreatedComment(), roleAssignmentPostDto.getRole());
            System.out.println("ffffffffffffffffffff");
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>("Role not found with name: " + roleAssignmentPostDto.getRole(), HttpStatus.NOT_FOUND);
        } catch (RoleAssignmentExistsException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<RoleAssignmentGetDto>(convertToDto(newRoleAssignment), HttpStatus.CREATED);

    }

    /*
        private RoleAssignment convertToEntity(RoleAssignmentGetDto roleAssignmentDto) {
            return modelMapper.map(roleAssignmentDto, RoleAssignment.class);
        }
    */
    private RoleAssignmentGetDto convertToDto(RoleAssignment roleAssignment) {
        return modelMapper.map(roleAssignment, RoleAssignmentGetDto.class);
    }

    private List<RoleAssignmentGetDto> convertManyToDTO(Iterable<RoleAssignment> role) {
        return StreamSupport.stream(role.spliterator(), false).toList()
                .stream()
                .map(this::convertToDto)
                .collect(toList());
    }
}
