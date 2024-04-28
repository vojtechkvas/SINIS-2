package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.election.business.CandidateService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.business.VoteService;
import cz.cvut.fit.kvasvojt.sinis.election.business.exception.MemberCannotVoteException;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Vote;
import cz.cvut.fit.kvasvojt.sinis.election.dto.VoteCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.dto.VoteResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@Tag(name = "Election")
@RestController
public class VoteController extends AbstractModelMapperController<Vote, VoteResponseDto, VoteCreateDto> {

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

    @Operation(summary = "Get all votes related to election", description = "This endpoint return votes related to election. Endpoint can filter out deleted votes.")

    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/elections/{electionId}/votes")
    public Collection<VoteResponseDto> getAllElectionId(@PathVariable Long electionId) {
        return convertManyToDTO(voteService.getByElectionId(electionId));
    }

    @Operation(summary = "Create vote", description = "Create vote and link it to member.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/votes")
    @Transactional
    public ResponseEntity<VoteResponseDto> create(@Validated @RequestBody VoteCreateDto voteCreateDto, @AuthenticationPrincipal Member loginMember) {

        Vote newVote = convertToEntity(voteCreateDto, loginMember);

        if (!voteService.canVote(newVote)) {
            throw new MemberCannotVoteException("Member cannot vote in this election");
        }

        voteService.addOnlineVotes(voteCreateDto.getCandidates());
        voteService.create(newVote);

        return new ResponseEntity<>(convertToDto(newVote), HttpStatus.CREATED);
    }

    public Vote convertToEntity(VoteCreateDto voteCreateDto, Member loginMember) {

        Member member = memberService.getValidEntityById(voteCreateDto.getIdMember());

        Vote newVote = convertToEntity(voteCreateDto);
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
    protected Class<Vote> getEntityClass() {
        return Vote.class;
    }

    @Override
    protected Class<VoteResponseDto> getDtoClass() {
        return VoteResponseDto.class;
    }
}
