package cz.cvut.fit.kvasvojt.sinis.modules.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.CommissarService;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Commissar;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.modules.election.dto.CommissarCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.election.dto.CommissarResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@Tag(name = "Election")
@RestController
public class CommissarController extends AbstractMemberController<Commissar, CommissarResponseDto, CommissarCreateDto> {


    private final CommissarService commissarService;
    private final ElectionService electionService;

    CommissarController(CommissarService commissarService, ModelMapper modelMapper, MemberService memberService, ElectionService electionService) {
        super(modelMapper, memberService);
        this.commissarService = commissarService;
        this.electionService = electionService;
    }

    @Operation(summary = "Get all commissars related to election", description = "This endpoint return commissars related to election. Endpoint can filter out deleted commissars.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @Parameter(name = "isNotDeleted", description = "Flag to indicate if deleted items should be excluded", example = "false")
    @Parameter(name = "idElection", description = "ID of the Election", example = "{{idElection}}")
    @GetMapping("/elections/{idElection}/commissars")
    @Parameter(name = "idElection", description = "The ID of the Election to update", example = "{{idElection}}")
    @PreAuthorize("@electionAuthorization.isCommissarOrChairMan(authentication, @electionService.getNotDeletedEntityById(#idElection))")
    public Collection<CommissarResponseDto> getAllByElectionsId(@PathVariable Long idElection, @RequestParam(required = false, defaultValue = "true", name = "isNotDeleted") boolean isNotDeleted) {
        return convertManyToDTO(commissarService.getByElectionsId(idElection, isNotDeleted));
    }


    @Operation(summary = "Create commissar", description = "Create commissar and link it to member.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"Member is already candidate in this election.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/commissars")
    @PreAuthorize("@electionAuthorization.isCommissarOrChairMan(authentication, @electionService.getNotDeletedEntityById(#commissarCreateDto.getIdElection()))")
    public ResponseEntity<CommissarResponseDto> create(@Validated @RequestBody CommissarCreateDto commissarCreateDto, @AuthenticationPrincipal Member loginMember) {

        Commissar newCommissar = convertToEntity(commissarCreateDto, loginMember);
        newCommissar = this.commissarService.create(newCommissar);

        return new ResponseEntity<>(convertToDto(newCommissar), HttpStatus.CREATED);
    }

    @Operation(summary = "Delete commissar", description = "This endpoint will soft delete commissar. In another words it will fill attribute related to deletion.")
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/commissars/{idCommissar}")
    @PreAuthorize("@electionAuthorization.isCommissarOrChairMan(authentication, @commissarService.getNotDeletedEntityById(#idCommissar).getElection())")
    public ResponseEntity<CommissarResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                         @Parameter(description = "The ID of the Commissar to delete", example = "{{idCommissar}}", required = true) @PathVariable Long idCommissar,
                                                         @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idCommissar, loginMember);
    }

    @Override
    protected AbstractMemberService<Commissar> getService() {
        return commissarService;
    }

    @Override
    protected Commissar convertToEntity(CommissarCreateDto commissarCreateDto, Member loginMember) {

        Election election = this.electionService.getNotDeletedEntityById(commissarCreateDto.getIdElection());

        Commissar newCommissar = super.convertToEntity(commissarCreateDto, loginMember);
        newCommissar.setElection(election);

        return newCommissar;
    }

    @Override
    protected Class<Commissar> getEntityClass() {
        return Commissar.class;
    }

    @Override
    protected Class<CommissarResponseDto> getDtoClass() {
        return CommissarResponseDto.class;
    }
}
