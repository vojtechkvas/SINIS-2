package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.*;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.CandidateGetDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.*;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CandidateController extends AbstractDeleteController<Candidate, CandidateGetDto, CreatedPostDto> {


    private final CandidateService candidateService;
    private final VoteService voteService;
    private final MemberService memberService;


    public CandidateController(CandidateService candidateService, VoteService voteService, MemberService memberService, ModelMapper modelMapper) {
        super(modelMapper);
        this.candidateService = candidateService;
        this.voteService = voteService;
        this.memberService = memberService;
    }


    @GetMapping("/members/{memberId}/vote-candidates")
        // @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    List<CandidateGetDto> getAll(@PathVariable Long memberId) {
        return convertManyToDTO(candidateService.readByMemberId(memberId));
    }


    @PostMapping("/members/{memberId}/votes/{voteId}/vote-candidates")
    public ResponseEntity<?> create(@RequestBody CreatedPostDto createdPostDto, @PathVariable Long memberId, @PathVariable Long voteId, @AuthenticationPrincipal Member loginMember) {

        Member member = this.memberService.getEntityById(memberId);

        Vote vote = this.voteService.getEntityById(voteId);

     //   Candidate newCandidate = new Candidate(loginMember, createdPostDto.getCreatedComment());
        Candidate newCandidate = new Candidate( );

           newCandidate = candidateService.create(newCandidate);

        return new ResponseEntity<>(convertToDto(newCandidate), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping(value = "/vote-candidates/{candidateId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long candidateId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, candidateId, loginMember);
    }

    @Override
    protected AbstractDeleteService<Candidate> getService() {
        return candidateService;
    }

    @Override
    protected Class<Candidate> getEntityClass() {
        return Candidate.class;
    }

    @Override
    protected Class<CandidateGetDto> getDtoClass() {
        return CandidateGetDto.class;
    }
}
