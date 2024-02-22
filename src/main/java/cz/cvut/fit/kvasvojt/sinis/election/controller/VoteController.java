package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.VoteService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.VoteDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Vote;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class VoteController extends MyModelMapper<Vote, VoteDto, VoteDto> {

    private final VoteService voteService;

    VoteController(VoteService voteService, ModelMapper modelMapper) {
        super(modelMapper);
        this.voteService = voteService;
    }

    @GetMapping("/votes")
    List<VoteDto> getAll() {
        return convertManyToDTO(voteService.getAll());
    }

    @Override
    protected Class<Vote> getEntityClass() {
        return Vote.class;
    }

    @Override
    protected Class<VoteDto> getDtoClass() {
        return VoteDto.class;
    }
}
