package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Address;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.CreatedDeleted;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import org.modelmapper.ModelMapper;
import org.springframework.data.repository.CrudRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public abstract class AbstractDeleteController<Entity extends CreatedDeleted, GetDto, PostDTO> extends  AbstractController<Entity, GetDto, PostDTO>{

    AbstractDeleteController(ModelMapper modelMapper) {
        super( modelMapper );
    }

  //  public abstract ResponseEntity<?> create(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long id, @AuthenticationPrincipal Member loginMember) ;

    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long id, @AuthenticationPrincipal Member loginMember) {
        Optional<Entity> entityOptional = getService().getById(id);

        if (entityOptional.isEmpty()) {
            return new ResponseEntity<>("Entity not found with ID: " + id, HttpStatus.NOT_FOUND);
        }

        Entity  updateEntity = entityOptional.get();
        try {
            updateEntity = getService().delete(loginMember, deletedPostDto.getDeletedComment(), updateEntity);
        } catch (EntityAlreadyDeletedException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
        }

        return new ResponseEntity<>(convertToDto(updateEntity), HttpStatus.OK);
    }

    protected abstract AbstractDeleteService<Entity> getService();
}
