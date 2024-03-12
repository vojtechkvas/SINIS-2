package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.CandidateService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.business.VoteService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.VoteGetDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Vote;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class VoteController extends MyModelMapper<Vote, VoteGetDto, VoteGetDto> {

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
    Iterable<VoteGetDto> getAllElectionId(@PathVariable Long electionId) {
        return convertManyToDTO(voteService.getByElectionId(electionId));
    }

    @PostMapping("/members/{memberId}/elections/{electionId}/votes")
    public ResponseEntity<?> create(@PathVariable Long memberId, @PathVariable Long electionId, @AuthenticationPrincipal Member loginMember) {

        Vote newVote = convertToEntity(loginMember, memberId, electionId, false);

        newVote = voteService.create(newVote);

        return new ResponseEntity<>(convertToDto(newVote), HttpStatus.CREATED);
    }


    @PostMapping("/members/{memberId}/candidates/{candidateId}/votes")
    public ResponseEntity<?> createWithCandidate(@PathVariable Long memberId, @PathVariable Long candidateId, @AuthenticationPrincipal Member loginMember) {

        Vote newVote = convertToEntityWithCandidate(loginMember, memberId, candidateId, true);

        newVote = voteService.create(newVote);
        candidateService.addVoteTo(candidateId);

        return new ResponseEntity<>(convertToDto(newVote), HttpStatus.CREATED);
    }


    protected Vote convertToEntity(/*VoteDto dto,*/ Member loginMember, Long memberId, Long electionId, boolean isOnline) {

        Member member = memberService.getValidAndCheckMemberById(memberId);
        Election election = electionService.getNotDeletedEntityById(electionId);

        // Vote newVote = convertToEntity(dto);
        Vote newVote = new Vote();
        newVote.setCreatedBy(loginMember);
        newVote.setMember(member);
        newVote.setElection(election);
        newVote.setIsOnline(isOnline);

        return newVote;
    }


    protected Vote convertToEntityWithCandidate(/*VoteDto dto,*/ Member loginMember, Long memberId, Long candidateId, boolean isOnline) {

        Member member = memberService.getValidAndCheckMemberById(memberId);
        Candidate candidate = candidateService.getNotDeletedEntityById(candidateId);

        // Vote newVote = convertToEntity(dto);
        Vote newVote = new Vote();
        newVote.setCreatedBy(loginMember);
        newVote.setMember(member);
        newVote.setElection(candidate.getElection());
        newVote.setIsOnline(isOnline);

        return newVote;
    }

    @Override
    protected Class<Vote> getEntityClass() {
        return Vote.class;
    }

    @Override
    protected Class<VoteGetDto> getDtoClass() {
        return VoteGetDto.class;
    }
}
