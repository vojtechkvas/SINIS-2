package cz.cvut.fit.kvasvojt.sinis.stuff.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.StuffAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.StuffService;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.exception.NumberOfStuffAssigmentExceededMaximum;
import cz.cvut.fit.kvasvojt.sinis.stuff.controller.dto.StuffAssignmentGetDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.controller.dto.StuffAssignmentPostDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class StuffAssignmentController extends AbstractDeleteController<StuffAssignment, StuffAssignmentGetDto , StuffAssignmentPostDto> {

    private final StuffAssignmentService stuffAssignmentService;
    private final MemberService memberService;

    StuffAssignmentController(StuffAssignmentService stuffAssignmentService, MemberService memberService, ModelMapper modelMapper) {
        super(modelMapper);
        this.stuffAssignmentService = stuffAssignmentService;
        this.memberService = memberService;
    }


    @GetMapping("/members/{memberId}/stuff-assignments")
  //  @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    List<StuffAssignmentGetDto> getAll(@PathVariable Long memberId) {
        return convertManyToDTO(stuffAssignmentService.readByMemberId(memberId));
    }


    @PostMapping("/members/{memberId}/stuff-assignments")
    // @PreAuthorize("hasRole('ROLE_GOD_ADMIN')")

    public ResponseEntity<?> create(@RequestBody @Validated StuffAssignmentPostDto stuffAssignmentPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }

        StuffAssignment newStuffAssignment  ;

        try {
            newStuffAssignment = this.stuffAssignmentService.create( loginMember, stuffAssignmentPostDto, memberOptional.get());
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>("Stuff with name " + stuffAssignmentPostDto.getStuff() + " not found in database.", HttpStatus.CONFLICT);
        } catch (NumberOfStuffAssigmentExceededMaximum e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }

        return new ResponseEntity<>(convertToDto(newStuffAssignment), HttpStatus.CREATED);

    }


    @Override
    @PatchMapping("/stuff-assignments/{stuffAssignmentsId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long stuffAssignmentsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, stuffAssignmentsId, loginMember);
    }

    @Override
    protected AbstractDeleteService<StuffAssignment> getService() {
        return stuffAssignmentService;
    }

    @Override
    protected Class<StuffAssignment> getEntityClass() {
        return StuffAssignment.class;
    }

    @Override
    protected Class<StuffAssignmentGetDto> getDtoClass() {
        return StuffAssignmentGetDto.class;
    }
}
