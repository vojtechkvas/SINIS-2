package cz.cvut.fit.kvasvojt.sinis.modules.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.business.ResourceUseService;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.ResourceUse;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.dto.ResourceUseResponseDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Printer")
@RestController
public class ResourceUseController extends AbstractModelMapperController<ResourceUse, ResourceUseResponseDto, ResourceUseResponseDto> {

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
