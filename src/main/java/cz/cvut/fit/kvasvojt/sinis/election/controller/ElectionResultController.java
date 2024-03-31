package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.business.exception.CandidateDoesNotHaveOfflineVotesException;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.dto.CandidateResultResponseDto;
import cz.cvut.fit.kvasvojt.sinis.election.dto.ElectionResultResponseDto;
import cz.cvut.fit.kvasvojt.sinis.election.repository.CandidateResult;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
public class ElectionResultController extends AbstractDeleteController<Election, ElectionResultResponseDto, ElectionResultResponseDto> {

    private final ElectionService electionService;

    ElectionResultController(ElectionService electionService, ModelMapper modelMapper) {
        super(modelMapper);
        this.electionService = electionService;
    }

    @GetMapping("/elections/{electionId}/results")
    @PreAuthorize("@electionAuthorization.isCommissarOrChairMan(authentication, @electionService.getNotDeletedEntityById(#electionId))")
    ElectionResultResponseDto getAllElectionId(@PathVariable Long electionId) {

        Election election = electionService.getNotDeletedEntityById(electionId);

        if (LocalDateTime.now().isBefore(election.getResultPublish())) {
            throw new TimeConflictException("Results can be access only after publish date: " + election.getResultPublish());
        }

        if (electionService.existsCandidateWithoutOfflineVotes(election)) {
            throw new CandidateDoesNotHaveOfflineVotesException("Some Candidate does not have offline votes.");
        }

        return convertCandidateResultManyToDTO(electionService.getCandidateResult(electionId), electionId);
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
    protected AbstractDeletedService<Election> getService() {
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
