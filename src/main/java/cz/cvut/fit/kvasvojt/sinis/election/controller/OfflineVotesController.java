package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.CandidateService;
import cz.cvut.fit.kvasvojt.sinis.election.business.OfflineVotesService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.OfflineVotesGetDto;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.OfflineVotesPostDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.OfflineVotes;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class OfflineVotesController extends AbstractDeleteController<OfflineVotes, OfflineVotesGetDto, OfflineVotesPostDto> {

    private final OfflineVotesService offlineVotesService;
    private final CandidateService candidateService;

    public OfflineVotesController(OfflineVotesService offlineVotesService, ModelMapper modelMapper, CandidateService candidateService) {
        super(modelMapper);
        this.offlineVotesService = offlineVotesService;
        this.candidateService = candidateService;
    }


    @GetMapping("/candidates/{candidateId}/offline-votes")
    Iterable<OfflineVotesGetDto> getAllByMemberId(@PathVariable Long candidateId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(offlineVotesService.getByCandidateId(candidateId, isNotDeleted));
    }

    @PostMapping("/candidates/{candidateId}/offline-votes")
    public ResponseEntity<?> create(@Validated @RequestBody OfflineVotesPostDto offlineVotesPostDto, @PathVariable Long candidateId, @AuthenticationPrincipal Member loginMember) {

        OfflineVotes newOfflineVotes = convertToEntity(offlineVotesPostDto, loginMember, candidateId);

        newOfflineVotes = offlineVotesService.create(newOfflineVotes);

        return new ResponseEntity<>(convertToDto(newOfflineVotes), HttpStatus.CREATED);
    }

    @Override
    @PatchMapping("/offline-votes/{offlineVotesId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long offlineVotesId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, offlineVotesId, loginMember);
    }


    protected OfflineVotes convertToEntity(OfflineVotesPostDto dto, Member loginMember, Long candidateId) {

        Candidate candidate = candidateService.getNotDeletedEntityById(candidateId);

        OfflineVotes offlineVotes = convertToEntity(dto, loginMember);
        offlineVotes.setCandidate(candidate);

        return offlineVotes;
    }

    @Override
    protected Class<OfflineVotes> getEntityClass() {
        return OfflineVotes.class;
    }

    @Override
    protected Class<OfflineVotesGetDto> getDtoClass() {
        return OfflineVotesGetDto.class;
    }

    @Override
    protected AbstractDeletedService<OfflineVotes> getService() {
        return offlineVotesService;
    }
}
