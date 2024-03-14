package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.CandidateService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.business.FileStorageService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.CandidateResponseDto;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.CandidateCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;

@RestController
public class CandidateController extends AbstractDeleteAndMemberController<Candidate, CandidateResponseDto, CandidateCreateDto> {


    private final CandidateService candidateService;
    private final ElectionService electionService;
    private final MemberService memberService;
    private final FileStorageService fileStorageService;


    public CandidateController(CandidateService candidateService, MemberService memberService, ModelMapper modelMapper, ElectionService electionService, FileStorageService fileStorageService) {
        super(modelMapper);
        this.candidateService = candidateService;
        this.memberService = memberService;
        this.electionService = electionService;
        this.fileStorageService = fileStorageService;
    }


    @GetMapping("/elections/{electionId}/candidates")
    // @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public Iterable<CandidateResponseDto> getAllByElection(@PathVariable Long electionId,
                                                      @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted
    ) {
        Election election = this.electionService.getNotDeletedEntityById(electionId);
        if (LocalDateTime.now().isBefore(election.getCandidatePublish())) {
            throw new TimeConflictException("Candidates can be access after publish date: " + election.getCandidatePublish());
        }

        return convertManyToDTO(candidateService.getByElectionId(electionId, isNotDeleted));
    }

    @GetMapping("/candidates/{candidateId}/files")
    // @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public ResponseEntity<byte[]> getCandidateFile(@PathVariable Long candidateId) {

        Candidate candidate = candidateService.getNotDeletedEntityById(candidateId);

        if (LocalDateTime.now().isBefore(candidate.getElection().getCandidatePublish())) {
            throw new TimeConflictException("Candidate can be access after publish date: " + candidate.getElection().getCandidatePublish());
        }

        try {
            byte[] pdfContent = Files.readAllBytes(fileStorageService.findFileName(candidate));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", "example.pdf");

            return new ResponseEntity<>(pdfContent, headers, HttpStatus.OK);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Transactional
    @PostMapping("/elections/{electionId}/member/{memberId}/candidates")
    public ResponseEntity<?> create(
            @PathVariable Long memberId, @PathVariable Long electionId,
            @AuthenticationPrincipal Member loginMember,
            @RequestParam(name = "file") MultipartFile file,
            @RequestParam(name = "createdComment") String createdComment

    ) {

        Election election = this.electionService.getNotDeletedEntityById(electionId);

        if (LocalDateTime.now().isBefore(election.getCandidateStart())) {
            throw new TimeConflictException("Candidate can only be created after start date: " + election.getCandidateStart());
        }

        Candidate newCandidate = convertToEntity(createdComment, loginMember, electionId, memberId);

        newCandidate = candidateService.create(newCandidate);


        fileStorageService.storeFilePDF(file, newCandidate);

        return new ResponseEntity<>(convertToDto(newCandidate), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping(value = "/candidates/{candidateId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long candidateId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, candidateId, loginMember);
    }


    protected Candidate convertToEntity(String createdComment, Member loginMember, Long electionId, Long memberId) {

        Member member = this.memberService.getValidEntityById(memberId);
        Election election = this.electionService.getNotDeletedEntityById(electionId);

        Candidate newCandidate = new Candidate();
        newCandidate.setCreatedBy(loginMember);
        newCandidate.setCreatedComment(createdComment);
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
    protected Class<CandidateResponseDto> getDtoClass() {
        return CandidateResponseDto.class;
    }
}
