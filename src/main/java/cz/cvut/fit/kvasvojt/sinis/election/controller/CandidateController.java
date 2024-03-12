package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.CandidateService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.CandidateGetDto;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.CandidatePostDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
public class CandidateController extends AbstractDeleteAndMemberController<Candidate, CandidateGetDto, CandidatePostDto> {


    private final CandidateService candidateService;
    private final ElectionService electionService;
    private final MemberService memberService;


    public CandidateController(CandidateService candidateService, MemberService memberService, ModelMapper modelMapper, ElectionService electionService) {
        super(modelMapper);
        this.candidateService = candidateService;
        this.memberService = memberService;
        this.electionService = electionService;
    }


    @GetMapping("/elections/{electionId}/candidates")
        // @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    Iterable<CandidateGetDto> getAllByElection(@PathVariable Long electionId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(candidateService.getByElectionId(electionId, isNotDeleted));
    }


    @PostMapping("/elections/{electionId}/member/{memberId}/candidates")
    public ResponseEntity<?> create(@RequestBody CandidatePostDto candidatePostDto, @PathVariable Long memberId, @PathVariable Long electionId, @AuthenticationPrincipal Member loginMember) {

        Election election = this.electionService.getNotDeletedEntityById(electionId);

        if (LocalDateTime.now().isBefore(election.getCandidatePublish())) {
            throw new TimeConflictException("Results can be access only after publish date: " + election.getCandidatePublish());
        }

        Candidate newCandidate = convertToEntity(candidatePostDto, loginMember, electionId, memberId);

        newCandidate = candidateService.create(newCandidate);

        return new ResponseEntity<>(convertToDto(newCandidate), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping(value = "/candidates/{candidateId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long candidateId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, candidateId, loginMember);
    }


    protected Candidate convertToEntity(CandidatePostDto candidatePostDto, Member loginMember, Long electionId, Long memberId) {

        Member member = this.memberService.getValidEntityById(memberId);
        Election election = this.electionService.getNotDeletedEntityById(electionId);


        Candidate newCandidate = new Candidate();
        newCandidate.setCreatedBy(loginMember);
        newCandidate.setCreatedComment(candidatePostDto.getCreatedComment());

        newCandidate.setFile(candidatePostDto.getFile());

        newCandidate.setMember(member);
        newCandidate.setElection(election);


        return newCandidate;
    }


    @Override
    protected AbstractDeletedAndMemberService<Candidate> getService() {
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
