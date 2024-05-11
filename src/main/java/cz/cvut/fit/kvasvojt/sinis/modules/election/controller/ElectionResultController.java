package cz.cvut.fit.kvasvojt.sinis.modules.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.exception.CandidateDoesNotHaveOfflineVotesException;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.modules.election.dto.CandidateResultResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.election.dto.ElectionResultResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.election.repository.CandidateResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Tag(name = "Election")
@RestController
public class ElectionResultController extends AbstractDeleteController<Election, ElectionResultResponseDto, ElectionResultResponseDto> {

    private final ElectionService electionService;

    ElectionResultController(ElectionService electionService, ModelMapper modelMapper) {
        super(modelMapper);
        this.electionService = electionService;
    }

    @Operation(summary = "Get result related to election", description = "This endpoint return result related to election.")
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @Parameter(name = "idElection", description = "ID of the Election", example = "{{idElection}}")
    @GetMapping("/elections/{idElection}/results")
    @Parameter(name = "idElection", description = "The ID of the Election to update", example = "{{idElection}}")
    @PreAuthorize("@electionAuthorization.isCommissarOrChairMan(authentication, @electionService.getNotDeletedEntityById(#idElection))")
    public ElectionResultResponseDto getAllElectionId(@PathVariable Long idElection) {

        Election election = electionService.getNotDeletedEntityById(idElection);

        if (LocalDateTime.now().isBefore(election.getResultPublish())) {
            throw new TimeConflictException("Results can be access only after publish date: " + election.getResultPublish());
        }

        if (electionService.existsCandidateWithoutOfflineVotes(election)) {
            throw new CandidateDoesNotHaveOfflineVotesException("Some Candidate does not have offline votes.");
        }

        return convertCandidateResultManyToDTO(electionService.getCandidateResult(idElection), idElection);
    }


    private ElectionResultResponseDto convertCandidateResultManyToDTO(Iterable<CandidateResult> candidateResults, Long electionId) {
        List<CandidateResultResponseDto> candidates = new ArrayList<>();

        for (CandidateResult candidateResult : candidateResults) {
            CandidateResultResponseDto dto = modelMapper.map(candidateResult, CandidateResultResponseDto.class);
            candidates.add(dto);
        }
        ElectionResultResponseDto electionResultResponseDto = new ElectionResultResponseDto();
        electionResultResponseDto.setCandidates(candidates);
        electionResultResponseDto.setElectionFraudPresent(electionService.isElectionFraudPresent(electionId));
        return electionResultResponseDto;
    }


    @Override
    protected AbstractDeleteService<Election> getService() {
        return electionService;
    }

    @Override
    protected Class<Election> getEntityClass() {
        return Election.class;
    }

    @Override
    protected Class<ElectionResultResponseDto> getDtoClass() {
        return ElectionResultResponseDto.class;
    }
}
