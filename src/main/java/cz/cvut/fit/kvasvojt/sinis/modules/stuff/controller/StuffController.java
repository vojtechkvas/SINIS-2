package cz.cvut.fit.kvasvojt.sinis.modules.stuff.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.business.StuffService;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.dto.StuffDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@Tag(name = "Stuff")
@RestController
public class StuffController extends AbstractModelMapperController<Stuff, StuffDto, StuffDto> {

    private final StuffService stuffService;

    StuffController(ModelMapper modelMapper, StuffService stuffService) {
        super(modelMapper);
        this.stuffService = stuffService;
    }

    @Operation(
            summary = "Get all stuff",
            description = "This endpoint returns all stuff."
    )
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/stuff")
    public Collection<StuffDto> getAll() {
        return convertManyToDTO(stuffService.getAll());
    }

    @Override
    protected Class<Stuff> getEntityClass() {
        return Stuff.class;
    }

    @Override
    protected Class<StuffDto> getDtoClass() {
        return StuffDto.class;
    }
}
