package cz.cvut.fit.kvasvojt.sinis.modules.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.ResourceUse;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.dto.ResourceUseResponseDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Printer")
@RestController
public class ResourceUseController extends AbstractModelMapperController<ResourceUse, ResourceUseResponseDto, ResourceUseResponseDto> {

    ResourceUseController(ModelMapper modelMapper) {
        super(modelMapper);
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
