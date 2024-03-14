package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.CandidateResultGetDto;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.ElectionResultGetDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.repository.CandidateResult;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
public class ElectionResultController extends AbstractDeleteController<Election, ElectionResultGetDto, ElectionResultGetDto> {

    private final ElectionService electionService;

    ElectionResultController(ElectionService electionService, ModelMapper modelMapper) {
        super(modelMapper);
        this.electionService = electionService;
    }

    @GetMapping("/elections/{electionId}/results")
    ElectionResultGetDto getAllElectionId(@PathVariable Long electionId) {

        Election election = electionService.getNotDeletedEntityById(electionId);

        if (LocalDateTime.now().isBefore(election.getResultPublish())) {
            throw new TimeConflictException("Results can be access only after publish date: " + election.getResultPublish());
        }

        return convertCandidateResultManyToDTO(electionService.getCandidateResult(electionId), electionId);
    }


    private ElectionResultGetDto convertCandidateResultManyToDTO(Iterable<CandidateResult> candidateResults, Long electionId) {
        List<CandidateResultGetDto> candidates = new ArrayList<>();

        for (CandidateResult candidateResult : candidateResults) {
            CandidateResultGetDto dto = modelMapper.map(candidateResult, CandidateResultGetDto.class);
            candidates.add(dto);
        }
        ElectionResultGetDto electionResultGetDto = new ElectionResultGetDto();
        electionResultGetDto.setCandidates(candidates);
        electionResultGetDto.setElectionFraudPresent(electionService.isElectionFraudPresent(electionId));
        return electionResultGetDto;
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
    protected Class<ElectionResultGetDto> getDtoClass() {
        return ElectionResultGetDto.class;
    }
}
