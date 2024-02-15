package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Optional;

public abstract class AbstractDeleteController<Entity extends CreatedDeleted, GetDto, PostDTO> extends MyModelMapper<Entity, GetDto, PostDTO> {

    public AbstractDeleteController(ModelMapper modelMapper) {
        super(modelMapper);
    }

    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long id, @AuthenticationPrincipal Member loginMember) {
        Optional<Entity> entityOptional = getService().getById(id);

        if (entityOptional.isEmpty()) {
            return new ResponseEntity<>("Entity not found with ID: " + id, HttpStatus.NOT_FOUND);
        }

        Entity updateEntity = entityOptional.get();
        try {
            updateEntity = getService().delete(loginMember, deletedPostDto.getDeletedComment(), updateEntity);
        } catch (EntityAlreadyDeletedException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
        }

        return new ResponseEntity<>(convertToDto(updateEntity), HttpStatus.OK);
    }

    protected abstract AbstractDeleteService<Entity> getService();
}
