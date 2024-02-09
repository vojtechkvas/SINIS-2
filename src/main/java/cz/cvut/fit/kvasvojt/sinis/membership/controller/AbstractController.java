package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.EntityWithId;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public abstract class AbstractController<Entity extends EntityWithId, GetDto, PostDTO> {

    protected final ModelMapper modelMapper;

    AbstractController(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    protected Entity convertToEntity(PostDTO dto) {
        return modelMapper.map(dto, getEntityClass());
    }

    protected GetDto convertToDto(Entity entity) {
        return modelMapper.map(entity, getDtoClass());
    }

    protected List<GetDto> convertManyToDTO(Iterable<Entity> entities) {
        return StreamSupport.stream(entities.spliterator(), false)
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    protected abstract Class<Entity> getEntityClass();
    protected abstract Class<GetDto> getDtoClass();


    protected abstract AbstractService<Entity> getService();

}
