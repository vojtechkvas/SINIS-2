package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.CandidateService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.business.VoteService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.VoteDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Vote;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VoteController extends MyModelMapper<Vote, VoteDto, VoteDto> {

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
    List<VoteDto> getAllElectionId(@PathVariable Long electionId) {
        return convertManyToDTO(voteService.getByElectionId(electionId));
    }

    @PostMapping("/members/{memberId}/elections/{electionId}/votes")
    public ResponseEntity<?> create(@Validated @RequestBody VoteDto votesPostDto, @PathVariable Long memberId, @PathVariable Long electionId, @AuthenticationPrincipal Member loginMember) {

        Vote newVote = convertToEntity(votesPostDto, loginMember, memberId, electionId, false);

        newVote = voteService.create(newVote);

        return new ResponseEntity<>(convertToDto(newVote), HttpStatus.CREATED);
    }


    @PostMapping("/members/{memberId}/elections/{electionId}/candidates/{candidateId}/votes")
    public ResponseEntity<?> create(@Validated @RequestBody VoteDto votesPostDto, @PathVariable Long memberId, @PathVariable Long electionId, @PathVariable Long candidateId, @AuthenticationPrincipal Member loginMember) {

        Vote newVote = convertToEntity(votesPostDto, loginMember, memberId, electionId, true);

        newVote = voteService.create(newVote);
        candidateService.addVoteTo(candidateId);

        return new ResponseEntity<>(convertToDto(newVote), HttpStatus.CREATED);
    }


    protected Vote convertToEntity(VoteDto dto, Member loginMember, Long memberId, Long electionId, boolean isOnline) {

        Member member = memberService.getEntityById(memberId);
        Election election = electionService.getEntityById(electionId);

        Vote newVote = convertToEntity(dto);
        newVote.setCreatedBy(loginMember);
        newVote.setMember(member);
        newVote.setElection(election);
        newVote.setIsOnline(isOnline);

        return modelMapper.map(dto, getEntityClass());
    }

    @Override
    protected Class<Vote> getEntityClass() {
        return Vote.class;
    }

    @Override
    protected Class<VoteDto> getDtoClass() {
        return VoteDto.class;
    }
}
