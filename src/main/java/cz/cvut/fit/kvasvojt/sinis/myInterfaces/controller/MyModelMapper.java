package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public abstract class MyModelMapper<Entity extends EntityWithId, ResponseDto, PostDTO> {

    protected final ModelMapper modelMapper;

    public MyModelMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    protected Entity convertToEntity(PostDTO dto) {
        return modelMapper.map(dto, getEntityClass());
    }

    protected ResponseDto convertToDto(Entity entity) {
        return modelMapper.map(entity, getDtoClass());
    }

    protected Iterable<ResponseDto> convertManyToDTO(Iterable<Entity> entities) {
        return StreamSupport.stream(entities.spliterator(), false)
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    protected abstract Class<Entity> getEntityClass();
    protected abstract Class<ResponseDto> getDtoClass();

}
