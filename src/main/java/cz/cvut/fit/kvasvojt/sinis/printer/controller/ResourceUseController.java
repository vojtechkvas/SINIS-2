package cz.cvut.fit.kvasvojt.sinis.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.printer.business.ResourceUseService;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.ResourceUseResponseDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.ResourceUse;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ResourceUseController extends MyModelMapper<ResourceUse, ResourceUseResponseDto, ResourceUseResponseDto> {

    private final ResourceUseService resourceUseService;

    ResourceUseController(ModelMapper modelMapper, ResourceUseService resourceUseService) {
        super(modelMapper);
        this.resourceUseService = resourceUseService;
    }


    @Override
    protected Class<ResourceUse> getEntityClass() {
        return ResourceUse.class;
    }

    @Override
    protected Class<ResourceUseResponseDto> getDtoClass() {
        return ResourceUseResponseDto.class;
    }
}
