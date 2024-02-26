package cz.cvut.fit.kvasvojt.sinis.stuff.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.StuffAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.StuffService;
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

@RestController
public class StuffAssignmentController extends AbstractDeleteController<StuffAssignment, StuffAssignmentGetDto, StuffAssignmentPostDto> {

    private final StuffAssignmentService stuffAssignmentService;
    private final MemberService memberService;
    private final StuffService stuffService;

    StuffAssignmentController(StuffAssignmentService stuffAssignmentService, MemberService memberService, ModelMapper modelMapper, StuffService stuffService) {
        super(modelMapper);
        this.stuffAssignmentService = stuffAssignmentService;
        this.memberService = memberService;
        this.stuffService = stuffService;
    }


    @GetMapping("/members/{memberId}/stuff-assignments")
        //  @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    List<StuffAssignmentGetDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(stuffAssignmentService.getByMemberId(memberId, isNotDeleted));
    }

    @PostMapping("/members/{memberId}/stuff-assignments")
    // @PreAuthorize("hasRole('ROLE_GOD_ADMIN')")

    public ResponseEntity<?> create(@RequestBody @Validated StuffAssignmentPostDto stuffAssignmentPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        StuffAssignment newStuffAssignment = convertToEntity(stuffAssignmentPostDto, loginMember, memberId);

        newStuffAssignment = this.stuffAssignmentService.create(newStuffAssignment);

        return new ResponseEntity<>(convertToDto(newStuffAssignment), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/stuff-assignments/{stuffAssignmentsId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long stuffAssignmentsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, stuffAssignmentsId, loginMember);
    }

    protected StuffAssignment convertToEntity(StuffAssignmentPostDto dto, Member loginMember, Long memberId) {

        Member member = this.memberService.getEntityById(memberId);
        Stuff stuff = this.stuffService.getByType(dto.getStuff());

        StuffAssignment newStuffAssignment = convertToEntity(dto, loginMember);
        System.out.println(newStuffAssignment.getCreatedBy());
        newStuffAssignment.setMember(member);
        newStuffAssignment.setStuff(stuff);

        return newStuffAssignment;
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
