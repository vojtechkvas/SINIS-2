package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.business.CandidateService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.business.FileStorageService;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.dto.CandidateCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.dto.CandidateResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.Collection;

@RestController
public class CandidateController extends AbstractMemberController<Candidate, CandidateResponseDto, CandidateCreateDto> {


    private final CandidateService candidateService;
    private final ElectionService electionService;
    private final FileStorageService fileStorageService;


    public CandidateController(CandidateService candidateService, MemberService memberService, ModelMapper modelMapper, ElectionService electionService, FileStorageService fileStorageService) {
        super(modelMapper, memberService);
        this.candidateService = candidateService;
        this.electionService = electionService;
        this.fileStorageService = fileStorageService;
    }


    @GetMapping("/elections/{electionId}/candidates")
    public Collection<CandidateResponseDto> getAllByElection(@PathVariable Long electionId,
                                                             @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted
    ) {
        Election election = this.electionService.getNotDeletedEntityById(electionId);
        if (LocalDateTime.now().isBefore(election.getCandidatePublish())) {
            throw new TimeConflictException("Candidates can be access after publish date: " + election.getCandidatePublish());
        }

        return convertManyToDTO(candidateService.getByElectionId(electionId, isNotDeleted));
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "PDF file retrieved",
                    content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/pdf"))
    })
    @GetMapping("/candidates/{idCandidate}/files")
    public ResponseEntity<byte[]> getCandidateFile(@PathVariable Long idCandidate) {

        Candidate candidate = candidateService.getNotDeletedEntityById(idCandidate);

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
    @PostMapping("/candidates")
    @PreAuthorize("@electionAuthorization.isCommissar(authentication, @electionService.getNotDeletedEntityById(#idElection))")
    public ResponseEntity<CandidateResponseDto> create(
            @AuthenticationPrincipal Member loginMember,
            @RequestParam(name = "file") MultipartFile file,
            @RequestParam(name = "idElection") Long idElection,
            @RequestParam(name = "idMember") Long idMember,
            @RequestParam(name = "createdComment") String createdComment

    ) {

        Election election = this.electionService.getNotDeletedEntityById(idElection);

        if (LocalDateTime.now().isBefore(election.getCandidateStart())) {
            throw new TimeConflictException("Candidate can only be created after start date: " + election.getCandidateStart());
        }

        Candidate newCandidate = convertToEntity(createdComment, loginMember, idElection, idMember);

        newCandidate = candidateService.create(newCandidate);


        fileStorageService.storeFilePDF(file, newCandidate);

        return new ResponseEntity<>(convertToDto(newCandidate), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping(value = "/candidates/{idCandidate}")
    @PreAuthorize("@electionAuthorization.isCommissar(authentication, @candidateService.getEntityById(#idCandidate).getElection())")
    public ResponseEntity<CandidateResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long idCandidate, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idCandidate, loginMember);
    }


    protected Candidate convertToEntity(String createdComment, Member loginMember, Long idElection, Long idMember) {

        Member member = this.memberService.getValidEntityById(idMember);
        Election election = this.electionService.getNotDeletedEntityById(idElection);

        Candidate newCandidate = new Candidate();
        newCandidate.setCreatedBy(loginMember);
        newCandidate.setCreatedComment(createdComment);
        newCandidate.setMember(member);
        newCandidate.setElection(election);

        return newCandidate;
    }


    @Override
    protected AbstractMemberService<Candidate> getService() {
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
