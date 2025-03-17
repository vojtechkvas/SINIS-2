package cz.cvut.fit.kvasvojt.sinis.modules.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractRecordableEntityService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractRecordableEntityController;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.CandidateService;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.VoteService;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Vote;
import cz.cvut.fit.kvasvojt.sinis.modules.election.dto.VoteCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.election.dto.VoteResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Map;

@Tag(name = "Election")
@RestController
public class VoteController extends AbstractRecordableEntityController<Vote, VoteResponseDto, VoteCreateDto> {

    private final VoteService voteService;
    private final MemberService memberService;
    private final ElectionService electionService;
    private final CandidateService candidateService;

    VoteController(VoteService voteService, ModelMapper modelMapper, MemberService memberService, ElectionService electionService, CandidateService candidateService) {
        super(modelMapper);
        this.voteService = voteService;
        this.memberService = memberService;
        this.electionService = electionService;
        this.candidateService = candidateService;
    }


    @Operation(summary = "Get all votes", description = "This endpoint will return all votes.")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping(value = "/votes")
    @PreAuthorize("@myAuthorization.isGodAdmin(authentication)")
    protected ResponseEntity<Page<VoteResponseDto>> getAll(
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(filterParams, pageable);
    }

    @Operation(summary = "Get all votes related to election", description = "This endpoint return votes related to election. Endpoint can filter out deleted votes.")

    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @Parameter(name = "idElection", description = "The id of the Election", example = "{{idElection}}")
    @GetMapping("/elections/{idElection}/votes")
    public Collection<VoteResponseDto> getAllElectionId(@PathVariable Long idElection) {
        return convertManyToDTO(voteService.getByElectionId(idElection));
    }

    @Operation(summary = "Create member vote", description = "Create vote and link it to member. For offline vote leave candidate empty, for online leave election empty.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"Member id = 1 already voted.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/votes")
    @Transactional
    public ResponseEntity<VoteResponseDto> create(@Validated @RequestBody VoteCreateDto voteCreateDto, @AuthenticationPrincipal Member loginMember) {

        Vote newVote = convertToEntity(voteCreateDto, loginMember);

        voteService.addOnlineVotes(voteCreateDto.getCandidates());
        newVote = voteService.create(newVote);

        return new ResponseEntity<>(convertToDto(newVote), HttpStatus.CREATED);
    }

    public Vote convertToEntity(VoteCreateDto voteCreateDto, Member loginMember) {

        Member member = memberService.getValidEntityById(voteCreateDto.getIdMember());

        Vote newVote = super.convertToEntity(voteCreateDto);

        newVote.setCreatedBy(loginMember);
        newVote.setMember(member);


        if (!voteCreateDto.getCandidates().isEmpty()) {
            Candidate candidate = candidateService.getNotDeletedEntityById(voteCreateDto.getCandidates().getFirst());
            newVote.setElection(candidate.getElection());
            newVote.setIsOnline(true);
        } else {
            newVote.setElection(electionService.getNotDeletedEntityById(voteCreateDto.getIdElection()));
            newVote.setIsOnline(false);
        }

        newVote.setCreatedBy(loginMember);

        return newVote;
    }

    @Override
    protected AbstractRecordableEntityService<Vote> getService() {
        return voteService;
    }

    @Override
    protected Class<Vote> getEntityClass() {
        return Vote.class;
    }

    @Override
    protected Class<VoteResponseDto> getDtoClass() {
        return VoteResponseDto.class;
    }
}
