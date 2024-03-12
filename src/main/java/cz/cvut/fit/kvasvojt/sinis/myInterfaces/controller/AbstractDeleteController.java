package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

public abstract class AbstractDeleteController<Entity extends CreatedDeleted, GetDto, PostDTO> extends MyModelMapper<Entity, GetDto, PostDTO> {

    public AbstractDeleteController(ModelMapper modelMapper) {
        super(modelMapper);
    }

    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long id, @AuthenticationPrincipal Member loginMember) {
        Entity updateEntity = getService().getEntityById(id);

        updateEntity = getService().delete(loginMember, deletedPostDto.getDeletedComment(), updateEntity);

        return new ResponseEntity<>(convertToDto(updateEntity), HttpStatus.OK);
    }


    protected Iterable<GetDto> getAllIsDeleted(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        if (isNotDeleted) {
            return convertManyToDTO(getService().getByDeletedAtIsNotNull()) ;
        } else {
            return convertManyToDTO(getService().getAll()) ;
        }
    }


    protected Entity convertToEntity(PostDTO dto, Member member) {
        Entity entity = convertToEntity(dto);
        entity.setCreatedBy(member);

        return entity;
    }


    protected abstract AbstractDeletedService<Entity> getService();
}
