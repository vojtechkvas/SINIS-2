package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.CandidateService;
import cz.cvut.fit.kvasvojt.sinis.election.business.OfflineVotesService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.OfflineVotesResponseDto;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.OfflineVotesCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.OfflineVotes;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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


    @GetMapping("/candidates/{candidateId}/offline-votes")
    Iterable<OfflineVotesResponseDto> getAllByMemberId(@PathVariable Long candidateId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(offlineVotesService.getByCandidateId(candidateId, isNotDeleted));
    }

    @PostMapping("/candidates/{candidateId}/offline-votes")
    public ResponseEntity<?> create(@Validated @RequestBody OfflineVotesCreateDto offlineVotesCreateDto, @PathVariable Long candidateId, @AuthenticationPrincipal Member loginMember) {

        OfflineVotes newOfflineVotes = convertToEntity(offlineVotesCreateDto, loginMember, candidateId);

        newOfflineVotes = offlineVotesService.create(newOfflineVotes);

        return new ResponseEntity<>(convertToDto(newOfflineVotes), HttpStatus.CREATED);
    }

    @Override
    @PatchMapping("/offline-votes/{offlineVotesId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long offlineVotesId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, offlineVotesId, loginMember);
    }


    protected OfflineVotes convertToEntity(OfflineVotesCreateDto dto, Member loginMember, Long candidateId) {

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
    protected Class<OfflineVotesResponseDto> getDtoClass() {
        return OfflineVotesResponseDto.class;
    }

    @Override
    protected AbstractDeletedService<OfflineVotes> getService() {
        return offlineVotesService;
    }
}
