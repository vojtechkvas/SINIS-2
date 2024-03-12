package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionTypeService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.ElectionTypeGetDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.ElectionType;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ElectionTypeController extends MyModelMapper<ElectionType, ElectionTypeGetDto, ElectionTypeGetDto> {

    private final ElectionTypeService electionTypeService;

    ElectionTypeController(ModelMapper modelMapper, ElectionTypeService electionTypeService) {
        super(modelMapper);
        this.electionTypeService = electionTypeService;
    }

    @GetMapping("/election-types")
    Iterable<ElectionTypeGetDto> getAll() {
        return convertManyToDTO(electionTypeService.getAll());
    }

    @Override
    protected Class<ElectionType> getEntityClass() {
        return ElectionType.class;
    }

    @Override
    protected Class<ElectionTypeGetDto> getDtoClass() {
        return ElectionTypeGetDto.class;
    }
}
