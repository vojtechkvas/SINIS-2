package cz.cvut.fit.kvasvojt.sinis.stuff.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.StuffAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.StuffService;
import cz.cvut.fit.kvasvojt.sinis.stuff.controller.dto.StuffAssignmentResponseDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.controller.dto.StuffAssignmentCreateDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class StuffAssignmentController extends AbstractDeleteAndMemberController<StuffAssignment, StuffAssignmentResponseDto, StuffAssignmentCreateDto> {

    private final StuffAssignmentService stuffAssignmentService;
    private final MemberService memberService;
    private final StuffService stuffService;

    StuffAssignmentController(StuffAssignmentService stuffAssignmentService, MemberService memberService, ModelMapper modelMapper, StuffService stuffService) {
        super(modelMapper);
        this.stuffAssignmentService = stuffAssignmentService;
        this.memberService = memberService;
        this.stuffService = stuffService;
    }

    @Override
    @GetMapping("/members/{memberId}/stuff-assignments")
    //  @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public Iterable<StuffAssignmentResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(memberId, isNotDeleted);
    }

    @PostMapping("/members/{memberId}/stuff-assignments")
    // @PreAuthorize("hasRole('ROLE_GOD_ADMIN')")

    public ResponseEntity<?> create(@RequestBody @Validated StuffAssignmentCreateDto stuffAssignmentCreateDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        StuffAssignment newStuffAssignment = convertToEntity(stuffAssignmentCreateDto, loginMember, memberId);

        newStuffAssignment = this.stuffAssignmentService.create(newStuffAssignment);

        return new ResponseEntity<>(convertToDto(newStuffAssignment), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/stuff-assignments/{stuffAssignmentsId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long stuffAssignmentsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, stuffAssignmentsId, loginMember);
    }

    protected StuffAssignment convertToEntity(StuffAssignmentCreateDto dto, Member loginMember, Long memberId) {

        Member member = this.memberService.getEntityById(memberId);
        Stuff stuff = this.stuffService.getByType(dto.getStuff());

        StuffAssignment newStuffAssignment = convertToEntity(dto, loginMember);
        newStuffAssignment.setMember(member);
        newStuffAssignment.setStuff(stuff);

        return newStuffAssignment;
    }


    @Override
    protected AbstractDeletedAndMemberService<StuffAssignment> getService() {
        return stuffAssignmentService;
    }

    @Override
    protected Class<StuffAssignment> getEntityClass() {
        return StuffAssignment.class;
    }

    @Override
    protected Class<StuffAssignmentResponseDto> getDtoClass() {
        return StuffAssignmentResponseDto.class;
    }
}
