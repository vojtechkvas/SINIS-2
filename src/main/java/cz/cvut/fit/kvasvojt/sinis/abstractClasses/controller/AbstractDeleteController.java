package cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;

public abstract class AbstractDeleteController<Entity extends RecordableDeleteEntity, ResponseDto, PostDTO> extends AbstractModelMapperController<Entity, ResponseDto, PostDTO> {

    public AbstractDeleteController(ModelMapper modelMapper) {
        super(modelMapper);
    }

    public ResponseEntity<ResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long id, @AuthenticationPrincipal Member loginMember) {
        Entity updateEntity = getService().getEntityById(id);

        updateEntity = getService().delete(loginMember, recordableDeleteEntityCreateDto.getDeletedComment(), updateEntity);

        return new ResponseEntity<>(convertToDto(updateEntity), HttpStatus.OK);
    }


    protected Collection<ResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        if (isNotDeleted) {
            return convertManyToDTO(getService().getByDeletedAtIsNotNull());
        } else {
            return convertManyToDTO(getService().getAll());
        }
    }


    protected Entity convertToEntity(PostDTO dto, Member createdBy) {
        Entity entity = convertToEntity(dto);
        entity.setCreatedBy(createdBy);

        return entity;
    }


    protected abstract AbstractDeleteService<Entity> getService();
}
