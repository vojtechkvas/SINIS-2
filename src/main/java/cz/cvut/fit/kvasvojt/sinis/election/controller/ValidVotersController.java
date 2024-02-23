package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.ValidVotersService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.ValidVotersGetDto;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.ValidVotersPostDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.ValidVoters;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ValidVotersController extends MyModelMapper<ValidVoters, ValidVotersGetDto, ValidVotersPostDto> {

    private final ValidVotersService validVotersService;

    ValidVotersController(ModelMapper modelMapper, ValidVotersService validVotersService) {
        super(modelMapper);
        this.validVotersService = validVotersService;
    }

    @GetMapping("/valid-voters")
    List<ValidVotersGetDto> getAll() {
        return convertManyToDTO(validVotersService.getAll());
    }

    @Override
    protected Class<ValidVoters> getEntityClass() {
        return ValidVoters.class;
    }

    @Override
    protected Class<ValidVotersGetDto> getDtoClass() {
        return ValidVotersGetDto.class;
    }
}
