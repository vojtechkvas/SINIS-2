package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.business.CandidateService;
import cz.cvut.fit.kvasvojt.sinis.election.business.OfflineVotesService;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.OfflineVotes;
import cz.cvut.fit.kvasvojt.sinis.election.dto.OfflineVotesCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.dto.OfflineVotesResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class OfflineVotesController extends AbstractDeleteController<OfflineVotes, OfflineVotesResponseDto, OfflineVotesCreateDto> {

    private final OfflineVotesService offlineVotesService;
    private final CandidateService candidateService;

    public OfflineVotesController(OfflineVotesService offlineVotesService, ModelMapper modelMapper, CandidateService candidateService) {
        super(modelMapper);
        this.offlineVotesService = offlineVotesService;
        this.candidateService = candidateService;
    }


    @GetMapping("/candidates/{idCandidate}/offline-votes")
    @PreAuthorize("@electionAuthorization.isCommissar(authentication, @candidateService.getEntityById(#idCandidate).getElection())")
    Iterable<OfflineVotesResponseDto> getAllByMemberId(@PathVariable Long idCandidate, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(offlineVotesService.getByCandidateId(idCandidate, isNotDeleted));
    }

    @PostMapping("/offline-votes")
    @PreAuthorize("@electionAuthorization.isCommissar(authentication, @candidateService.getEntityById(#offlineVotesCreateDto.getIdCandidate()).getElection())")
    public ResponseEntity<OfflineVotesResponseDto> create(@Validated @RequestBody OfflineVotesCreateDto offlineVotesCreateDto, @AuthenticationPrincipal Member loginMember) {

        OfflineVotes newOfflineVotes = convertToEntity(offlineVotesCreateDto, loginMember);

        newOfflineVotes = offlineVotesService.create(newOfflineVotes);

        return new ResponseEntity<>(convertToDto(newOfflineVotes), HttpStatus.CREATED);
    }

    @Override
    @PatchMapping("/offline-votes/{idOfflineVotes}")
    @PreAuthorize("@electionAuthorization.isCommissar(authentication, @offlineVotesService.getEntityById(#idOfflineVotes).getCandidate().getElection())")
    public ResponseEntity<OfflineVotesResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long idOfflineVotes, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idOfflineVotes, loginMember);
    }

    @Override
    protected OfflineVotes convertToEntity(OfflineVotesCreateDto offlineVotesCreateDto, Member loginMember) {

        Candidate candidate = candidateService.getNotDeletedEntityById(offlineVotesCreateDto.getIdCandidate());

        OfflineVotes offlineVotes = super.convertToEntity(offlineVotesCreateDto, loginMember);
        offlineVotes.setCandidate(candidate);

        return offlineVotes;
    }

    @Override
    protected Class<OfflineVotes> getEntityClass() {
        return OfflineVotes.class;
    }

    @Override
    protected Class<OfflineVotesResponseDto> getDtoClass() {
        return OfflineVotesResponseDto.class;
    }

    @Override
    protected AbstractDeleteService<OfflineVotes> getService() {
        return offlineVotesService;
    }
}
