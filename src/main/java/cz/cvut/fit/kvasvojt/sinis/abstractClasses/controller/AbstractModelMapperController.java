package cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.Identifiable;
import org.modelmapper.ModelMapper;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public abstract class AbstractModelMapperController<Entity extends Identifiable, ResponseDto, PostDTO> {

    protected final ModelMapper modelMapper;

    public AbstractModelMapperController(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    protected Entity convertToEntity(PostDTO dto) {
        return modelMapper.map(dto, getEntityClass());
    }

    protected ResponseDto convertToDto(Entity entity) {
        return modelMapper.map(entity, getDtoClass());
    }

    protected Collection<ResponseDto> convertManyToDTO(Iterable<Entity> entities) {
        return StreamSupport.stream(entities.spliterator(), false)
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    protected abstract Class<Entity> getEntityClass();

    protected abstract Class<ResponseDto> getDtoClass();

}
