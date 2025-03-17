package cz.cvut.fit.kvasvojt.sinis.modules.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.ElectionTypeService;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.ElectionType;
import cz.cvut.fit.kvasvojt.sinis.modules.election.dto.ElectionCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.election.dto.ElectionResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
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

@Tag(name = "Election")
@RestController
public class ElectionController extends AbstractDeleteController<Election, ElectionResponseDto, ElectionCreateDto> {

    private final ElectionService electionService;
    private final ElectionTypeService electionTypeService;

    ElectionController(ElectionService electionService, ModelMapper modelMapper, ElectionTypeService electionTypeService) {
        super(modelMapper);
        this.electionService = electionService;
        this.electionTypeService = electionTypeService;
    }

    @Operation(summary = "Get all elections", description = "This endpoint return all elections.")
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/elections")
    public ResponseEntity<Page<ElectionResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }

    @Operation(summary = "Get election", description = "This endpoint return election by id.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/elections/{idElection}")
    @Parameter(name = "idElection", description = "The id of the Election", example = "{{idElection}}")
    public ResponseEntity<ElectionResponseDto> getElection(@PathVariable Long idElection) {
        return new ResponseEntity<>(convertToDto(electionService.getEntityById(idElection)), HttpStatus.OK);

    }


    @Operation(summary = "Create election", description = "Create election and link it to member.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/elections")
    @PreAuthorize("@electionAuthorization.isChairMan(authentication)")
    public ElectionResponseDto create(@RequestBody @Validated ElectionCreateDto electionCreateDto, @AuthenticationPrincipal Member loginMember) {

        Election newElection = this.convertToEntity(electionCreateDto, loginMember);

        newElection = this.electionService.create(newElection);

        return convertToDto(newElection);

    }

    @Operation(summary = "Delete election", description = "This endpoint will soft delete election. In another words it will fill attributes related to deletion.")
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/elections/{idElection}")
    @PreAuthorize("@electionAuthorization.isChairMan(authentication)")
    public ResponseEntity<ElectionResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                        @Parameter(description = "The id of the Election to delete", example = "{{idElection}}", required = true) @PathVariable Long idElection,
                                                        @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idElection, loginMember);
    }

    @Override
    protected Election convertToEntity(ElectionCreateDto electionCreateDto, Member member) {

        ElectionType electionType = electionTypeService.getByType(electionCreateDto.getElectionType());

        Election entity = super.convertToEntity(electionCreateDto, member);
        entity.setElectionType(electionType);

        return entity;
    }


    @Override
    protected AbstractDeleteService<Election> getService() {
        return electionService;
    }

    @Override
    protected Class<Election> getEntityClass() {
        return Election.class;
    }

    @Override
    protected Class<ElectionResponseDto> getDtoClass() {
        return ElectionResponseDto.class;
    }
}
