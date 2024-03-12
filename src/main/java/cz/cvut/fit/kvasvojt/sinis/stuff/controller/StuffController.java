package cz.cvut.fit.kvasvojt.sinis.stuff.controller;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.StuffService;
import cz.cvut.fit.kvasvojt.sinis.stuff.controller.dto.StuffDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.Stuff;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StuffController extends MyModelMapper<Stuff, StuffDto, StuffDto> {

    private final StuffService stuffService;

    StuffController(ModelMapper modelMapper, StuffService stuffService) {
        super(modelMapper);
        this.stuffService = stuffService;
    }

    @GetMapping("/stuff")
    Iterable<StuffDto> getAll() {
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
