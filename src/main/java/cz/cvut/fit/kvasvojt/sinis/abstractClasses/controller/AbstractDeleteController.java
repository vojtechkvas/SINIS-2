package cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.CreatedDeleted;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.DeletedCreateDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

public abstract class AbstractDeleteController<Entity extends CreatedDeleted, ResponseDto, PostDTO> extends MyModelMapper<Entity, ResponseDto, PostDTO> {

    public AbstractDeleteController(ModelMapper modelMapper) {
        super(modelMapper);
    }

    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long id, @AuthenticationPrincipal Member loginMember) {
        Entity updateEntity = getService().getEntityById(id);

        updateEntity = getService().delete(loginMember, deletedCreateDto.getDeletedComment(), updateEntity);

        return new ResponseEntity<>(convertToDto(updateEntity), HttpStatus.OK);
    }


    protected Iterable<ResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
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


    protected abstract AbstractDeletedService<Entity> getService();
}
