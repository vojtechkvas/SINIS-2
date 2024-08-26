package cz.cvut.fit.kvasvojt.sinis.modules.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.ElectionTypeService;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.ElectionType;
import cz.cvut.fit.kvasvojt.sinis.modules.election.dto.ElectionTypeResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@Tag(name = "Election")
@RestController
public class ElectionTypeController extends AbstractModelMapperController<ElectionType, ElectionTypeResponseDto, ElectionTypeResponseDto> {

    private final ElectionTypeService electionTypeService;

    ElectionTypeController(ModelMapper modelMapper, ElectionTypeService electionTypeService) {
        super(modelMapper);
        this.electionTypeService = electionTypeService;
    }


    @Operation(summary = "Get all election types", description = "This endpoint return result related to election.")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/election-types")
    public Collection<ElectionTypeResponseDto> getAll() {
        return convertManyToDTO(electionTypeService.getAll());
    }

    @Override
    protected Class<ElectionType> getEntityClass() {
        return ElectionType.class;
    }

    @Override
    protected Class<ElectionTypeResponseDto> getDtoClass() {
        return ElectionTypeResponseDto.class;
    }
}
