package cz.cvut.fit.kvasvojt.sinis.modules.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.CandidateService;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.OfflineVotesService;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.OfflineVotes;
import cz.cvut.fit.kvasvojt.sinis.modules.election.dto.OfflineVotesCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.election.dto.OfflineVotesResponseDto;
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
public class OfflineVotesController extends AbstractDeleteController<OfflineVotes, OfflineVotesResponseDto, OfflineVotesCreateDto> {

    private final OfflineVotesService offlineVotesService;
    private final CandidateService candidateService;

    public OfflineVotesController(OfflineVotesService offlineVotesService, ModelMapper modelMapper, CandidateService candidateService) {
        super(modelMapper);
        this.offlineVotesService = offlineVotesService;
        this.candidateService = candidateService;
    }

    @Operation(summary = "Get all offline votes related to candidate", description = "This endpoint return offline votes related to candidate. Endpoint can filter out deleted offline votes.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @Parameter(name = "idCandidate", description = "ID of the Candidate", example = "{{idCandidate}}")
    @Parameter(description = "Flag to indicate if deleted items should be excluded", example = "false", name = "isNotDeleted")
    @GetMapping("/candidates/{idCandidate}/offline-votes")
    @Parameter(name = "idCandidate", description = "The ID of the Candidate to update", example = "{{idCandidate}}")
    @PreAuthorize("@electionAuthorization.isCommissar(authentication, @candidateService.getEntityById(#idCandidate).getElection())")
    public Collection<OfflineVotesResponseDto> getAllByMemberId(
            @PathVariable Long idCandidate,
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted
    ) {
        return convertManyToDTO(offlineVotesService.getByCandidateId(idCandidate, isNotDeleted));
    }

    @Operation(summary = "Create offline vote", description = "Create offline vote and link it to member.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"Candidate already has offline votes, maybe try to delete them.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/offline-votes")
    @PreAuthorize("@electionAuthorization.isCommissar(authentication, @candidateService.getEntityById(#offlineVotesCreateDto.getIdCandidate()).getElection())")
    public ResponseEntity<OfflineVotesResponseDto> create(@Validated @RequestBody OfflineVotesCreateDto offlineVotesCreateDto, @AuthenticationPrincipal Member loginMember) {

        OfflineVotes newOfflineVotes = convertToEntity(offlineVotesCreateDto, loginMember);

        newOfflineVotes = offlineVotesService.create(newOfflineVotes);

        return new ResponseEntity<>(convertToDto(newOfflineVotes), HttpStatus.CREATED);
    }

    @Operation(summary = "Delete offline vote", description = "This endpoint will soft delete offline vote. In another words it will fill attribute related to deletion.")
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/offline-votes/{idOfflineVotes}")
    @PreAuthorize("@electionAuthorization.isCommissar(authentication, @offlineVotesService.getEntityById(#idOfflineVotes).getCandidate().getElection())")
    public ResponseEntity<OfflineVotesResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                            @Parameter(description = "The ID of the OfflineVotes to delete", example = "{{idOfflineVotes}}", required = true) @PathVariable Long idOfflineVotes,
                                                            @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idOfflineVotes, loginMember);
    }

    @Override
    protected OfflineVotes convertToEntity(OfflineVotesCreateDto offlineVotesCreateDto, Member loginMember) {

        Candidate candidate = candidateService.getNotDeletedEntityById(offlineVotesCreateDto.getIdCandidate());

        OfflineVotes offlineVotes = super.convertToEntity(offlineVotesCreateDto, loginMember);
        offlineVotes.setCandidate(candidate);

        return offlineVotes;
    }

    @Override
    protected Class<OfflineVotes> getEntityClass() {
        return OfflineVotes.class;
    }

    @Override
    protected Class<OfflineVotesResponseDto> getDtoClass() {
        return OfflineVotesResponseDto.class;
    }

    @Override
    protected AbstractDeleteService<OfflineVotes> getService() {
        return offlineVotesService;
    }
}
