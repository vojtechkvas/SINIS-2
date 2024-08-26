package cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import org.modelmapper.ModelMapper;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Collection;
import java.util.stream.StreamSupport;

@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public abstract class AbstractModelMapperController<E extends Identifiable, R, P> {

    protected final ModelMapper modelMapper;

    protected AbstractModelMapperController(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    protected E convertToEntity(P dto) {
        return modelMapper.map(dto, getEntityClass());
    }

    protected R convertToDto(E entity) {
        return modelMapper.map(entity, getDtoClass());
    }

    protected Collection<R> convertManyToDTO(Iterable<E> entities) {
        return StreamSupport.stream(entities.spliterator(), false)
                .map(this::convertToDto)
                .toList();
    }

    protected abstract Class<E> getEntityClass();

    protected abstract Class<R> getDtoClass();

}
