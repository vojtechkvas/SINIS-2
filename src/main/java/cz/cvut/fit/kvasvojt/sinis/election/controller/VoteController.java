package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.election.business.CandidateService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.business.VoteService;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Vote;
import cz.cvut.fit.kvasvojt.sinis.election.dto.VoteCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.dto.VoteResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/elections/{electionId}/votes")
    Iterable<VoteResponseDto> getAllElectionId(@PathVariable Long electionId) {
        return convertManyToDTO(voteService.getByElectionId(electionId));
    }

    @PostMapping("/votes")
    public ResponseEntity<?> create(@Validated @RequestBody VoteCreateDto voteCreateDto, @AuthenticationPrincipal Member loginMember) {

        Vote newVote = convertToEntity(voteCreateDto, loginMember);
        voteService.create(newVote);

        return new ResponseEntity<>(convertToDto(newVote), HttpStatus.CREATED);
    }

    public Vote convertToEntity(VoteCreateDto voteCreateDto, Member loginMember) {

        Member member = memberService.getValidEntityById(voteCreateDto.getIdMember());

        Vote newVote = convertToEntity(voteCreateDto);
        newVote.setMember(member);

        if (voteCreateDto.getIdCandidate() != null) {
            Candidate candidate = candidateService.getNotDeletedEntityById(voteCreateDto.getIdCandidate());
            newVote.setElection(candidate.getElection());
            newVote.setIsOnline(true);
            candidateService.addVoteTo(candidate);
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
