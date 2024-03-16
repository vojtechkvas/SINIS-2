package cz.cvut.fit.kvasvojt.sinis.stuff.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.StuffAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.StuffService;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import cz.cvut.fit.kvasvojt.sinis.stuff.dto.StuffAssignmentCreateDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.dto.StuffAssignmentResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class StuffAssignmentController extends AbstractDeleteAndMemberController<StuffAssignment, StuffAssignmentResponseDto, StuffAssignmentCreateDto> {

    private final StuffAssignmentService stuffAssignmentService;
    private final StuffService stuffService;

    StuffAssignmentController(StuffAssignmentService stuffAssignmentService, MemberService memberService, ModelMapper modelMapper, StuffService stuffService) {
        super(modelMapper, memberService);
        this.stuffAssignmentService = stuffAssignmentService;
        this.stuffService = stuffService;
    }

    @Override
    @GetMapping("/members/{idMember}/stuff-assignments")
    //  @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #idMember == authentication.principal.getIdMember())")
    public Iterable<StuffAssignmentResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(idMember, isNotDeleted);
    }

    @PostMapping("/stuff-assignments")
    // @PreAuthorize("hasRole('ROLE_GOD_ADMIN')")

    public ResponseEntity<?> create(@RequestBody @Validated StuffAssignmentCreateDto stuffAssignmentCreateDto, @AuthenticationPrincipal Member loginMember) {
        System.out.println(" newStuffAssignment newStuffAssignment");
        StuffAssignment newStuffAssignment = convertToEntity(stuffAssignmentCreateDto, loginMember);
        System.out.println("newStuffAssignment");
        System.out.println(newStuffAssignment.getMember());
        System.out.println(newStuffAssignment.getStuff());
        System.out.println(newStuffAssignment);
        newStuffAssignment = this.stuffAssignmentService.create(newStuffAssignment);

        return new ResponseEntity<>(convertToDto(newStuffAssignment), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/stuff-assignments/{stuffAssignmentsId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long stuffAssignmentsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, stuffAssignmentsId, loginMember);
    }

    @Override
    protected StuffAssignment convertToEntity(StuffAssignmentCreateDto dto, Member loginMember) {

        Stuff stuff = this.stuffService.getByType(dto.getStuff());
        Member member = this.memberService.getValidEntityById(dto.getIdMember());

        StuffAssignment newStuffAssignment = super.convertToEntity(dto, loginMember);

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
