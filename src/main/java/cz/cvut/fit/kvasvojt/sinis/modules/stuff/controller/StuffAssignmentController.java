package cz.cvut.fit.kvasvojt.sinis.modules.stuff.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.business.StuffAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.business.StuffService;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.StuffAssignment;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.dto.StuffAssignmentCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.dto.StuffAssignmentResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "Stuff")
@RestController
public class StuffAssignmentController extends AbstractMemberController<StuffAssignment, StuffAssignmentResponseDto, StuffAssignmentCreateDto> {

    private final StuffAssignmentService stuffAssignmentService;
    private final StuffService stuffService;

    StuffAssignmentController(StuffAssignmentService stuffAssignmentService, MemberService memberService, ModelMapper modelMapper, StuffService stuffService) {
        super(modelMapper, memberService);
        this.stuffAssignmentService = stuffAssignmentService;
        this.stuffService = stuffService;
    }

    @Operation(
            summary = "Get all stuff assignments related to member",
            description = "This endpoint return stuff assignments related to member. Endpoint can filter out deleted stuff assignments."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/members/{idMember}/stuff-assignments")
    @PreAuthorize("@myAuthorization.isStuffAdminOrOwner(authentication, #idMember)")
    public ResponseEntity<Page<StuffAssignmentResponseDto>> getAllByMemberId(
            @PathVariable Long idMember,
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            Map<String, String> filterParams,
            @RequestParam(required = false, defaultValue = "sort=createdAt,DESC")
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAllByMemberId(idMember, isNotDeleted, filterParams, pageable);
    }

    @Operation(
            summary = "Create stuff assignments",
            description = "Create stuff assignments and link it to member."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\": \"Member has to own BASIC_MEMBERSHIP\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/stuff-assignments")
    @PreAuthorize("@myAuthorization.isStuffAdmin(authentication)")
    public ResponseEntity<StuffAssignmentResponseDto> create(@RequestBody @Validated StuffAssignmentCreateDto stuffAssignmentCreateDto, @AuthenticationPrincipal Member loginMember) {

        StuffAssignment newStuffAssignment = convertToEntity(stuffAssignmentCreateDto, loginMember);

        newStuffAssignment = this.stuffAssignmentService.create(newStuffAssignment);

        return new ResponseEntity<>(convertToDto(newStuffAssignment), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete stuff assignments",
            description = "This endpoint will soft delete stuff assignments. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/stuff-assignments/{idStuffAssignment}")
    public ResponseEntity<StuffAssignmentResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                               @Parameter(description = "The id of the StuffAssignment to delete", example = "{{idStuffAssignment}}", required = true) @PathVariable Long idStuffAssignment,
                                                               @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idStuffAssignment, loginMember);
    }

    @Override
    protected StuffAssignment convertToEntity(StuffAssignmentCreateDto dto, Member loginMember) {

        Stuff stuff = this.stuffService.getByType(dto.getStuff());
        Member member = this.memberService.getValidEntityById(dto.getIdMember());
        dto.setIdMember(member.getIdMember());
        StuffAssignment newStuffAssignment = super.convertToEntity(dto, loginMember);

        newStuffAssignment.setStuff(stuff);

        return newStuffAssignment;
    }


    @Override
    protected AbstractMemberService<StuffAssignment> getService() {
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
