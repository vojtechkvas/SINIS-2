package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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

import java.io.IOException;
import java.nio.file.Files;
import java.util.Collection;

@Tag(name = "Election")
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

    @Operation(summary = "Get all candidate related to election", description = "This endpoint return candidate related to election. Endpoint can filter out deleted candidates.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("@electionAuthorization.isCommissar(authentication, @electionService.getEntityById(#idElection))")
    @GetMapping("/elections/{idElection}/candidates")
    @Parameter(name = "idElection", description = "The ID of the Election to update", example = "{{idElection}}")
    public Collection<CandidateResponseDto> getAllByElection(
            @PathVariable Long idElection,
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted
    ) {
        return convertManyToDTO(candidateService.getByElectionId(idElection, isNotDeleted));
    }

    @Operation(summary = "Get candidate file", description = "This endpoint return file related to candidate, which was created by candidate and should encourage to vote for him.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}"))),
            @ApiResponse(responseCode = "200", description = "PDF file retrieved",
                    content = @io.swagger.v3.oas.annotations.media.Content(mediaType = "application/pdf")
            )
    })
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("@electionAuthorization.isCommissar(authentication, @candidateService.getEntityById(#idCandidate).getElection())")
    @GetMapping(value = "/candidates/{idCandidate}/files", produces = MediaType.APPLICATION_PDF_VALUE)
    @Parameter(name = "idCandidate", description = "The ID of the Candidate to update", example = "{{idCandidate}}")
    public ResponseEntity<byte[]> getCandidateFile(@PathVariable Long idCandidate) {

        Candidate candidate = candidateService.getNotDeletedEntityById(idCandidate);

        try {

            byte[] pdfContent = Files.readAllBytes(fileStorageService.findFileName(candidate));

            //   HttpHeaders headers = new HttpHeaders();
            //   headers.setContentType(MediaType.APPLICATION_PDF);
            //    headers.setContentDispositionFormData("filename", "example.pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=file.pdf");


            //    return new ResponseEntity<>(pdfContent, headers, HttpStatus.OK);


            return ResponseEntity.ok()
                    .headers(headers)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfContent);


        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @Operation(summary = "Create candidate", description = "Create candidate and link it to member.")
    @Transactional
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/candidates")
    @PreAuthorize("@electionAuthorization.isCommissar(authentication, @electionService.getEntityById(#candidateCreateDto.idElection))")

    // @PreAuthorize("@electionAuthorization.isCommissar(authentication, @electionService.getNotDeletedEntityById(#candidateCreateDto.idElection))")
    public ResponseEntity<CandidateResponseDto> create(
            @AuthenticationPrincipal Member loginMember,
            //   MultipartHttpServletRequest request,

            @Validated @ModelAttribute CandidateCreateDto candidateCreateDto
            //   @Validated @RequestBody CandidateCreateDto candidateCreateDto
    ) {


        Candidate newCandidate = convertToEntity(candidateCreateDto, loginMember);

        newCandidate = candidateService.create(newCandidate);


        fileStorageService.storeFilePDF(candidateCreateDto.getFile(), newCandidate);

        return new ResponseEntity<>(convertToDto(newCandidate), HttpStatus.CREATED);
    }

    /*
        @Operation(summary = "Create candidate", description = "Create candidate and link it to member.")
        @Transactional
        @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
        @ResponseStatus(HttpStatus.CREATED)
        @PostMapping("/candidates")
        @PreAuthorize("@electionAuthorization.isCommissar(authentication, @electionService.getNotDeletedEntityById(#idElection))")
        public ResponseEntity<CandidateResponseDto> create(
                @AuthenticationPrincipal Member loginMember,

              @RequestParam(name = "file") MultipartFile file,
            @RequestParam(name = "idElection") Long idElection,
              @RequestParam(name = "idMember") Long idMember,
               @RequestParam(name = "createdComment") String createdComment

        //     @Parameter(description = "add PDF file", example = "{{pokus.pdf}}", required = true) @RequestParam(name = "file") MultipartFile file,
        //      @Parameter(description = "The ID of the Election to create", example = "{{idElection}}", required = true) @RequestParam(name = "idElection") Long idElection,
        //      @Parameter(description = "The ID of the Member to create", example = "{{idMember}}", required = true) @RequestParam(name = "idMember") Long idMember,
        //       @Parameter(description = "Created comment", example = "new candidate", required = true) @RequestParam(name = "createdComment") String createdComment
    //RequestPart

    //RequestPart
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
    */

    @Operation(summary = "Delete candidate", description = "This endpoint will soft delete candidate. In another words it will fill attribute related to deletion.")
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping(value = "/candidates/{idCandidate}")
    @PreAuthorize("@electionAuthorization.isCommissar(authentication, @candidateService.getEntityById(#idCandidate).getElection())")
    public ResponseEntity<CandidateResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                         @Parameter(description = "The ID of the Candidate to delete", example = "{{idCandidate}}", required = true) @PathVariable Long idCandidate,
                                                         @AuthenticationPrincipal Member loginMember) {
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
    protected Candidate convertToEntity(CandidateCreateDto candidateCreateDto, Member loginMember) {

        Member member = this.memberService.getValidEntityById(candidateCreateDto.getIdMember());
        Election election = this.electionService.getNotDeletedEntityById(candidateCreateDto.getIdElection());

        Candidate newCandidate = super.convertToEntity(candidateCreateDto, loginMember);

        // member has to be valid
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
