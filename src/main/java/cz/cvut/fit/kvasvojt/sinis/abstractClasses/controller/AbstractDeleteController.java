package cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

public abstract class AbstractDeleteController<Entity extends RecordableDeleteEntity, ResponseDto, PostDTO> extends AbstractModelMapperController<Entity, ResponseDto, PostDTO> {

    public AbstractDeleteController(ModelMapper modelMapper) {
        super(modelMapper);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "400",// description = "Entity not found",
                    content = @Content(schema = @Schema(example = "{\"deletedComment\": \"Delete comment cannot be blank.\"}"))),
            @ApiResponse(responseCode = "404",// description = "Entity not found",
                    content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 520 not found.\"}"))),
            @ApiResponse(responseCode = "409", description = "Entity already deleted",
                    content = @Content(mediaType = "application/json", schema = @Schema(example = "{\"message\": \"The entity has already been deleted.\"}")))
    })
    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(MyEntityNotFoundException.class)
    public ResponseEntity<ResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long id, @AuthenticationPrincipal Member loginMember) {

        Entity updateEntity = getService().getEntityById(id);
        updateEntity = getService().delete(loginMember, recordableDeleteEntityCreateDto.getDeletedComment(), updateEntity);

        return new ResponseEntity<>(convertToDto(updateEntity), HttpStatus.OK);
    }

    @ResponseStatus(HttpStatus.OK)
    @Parameter(description = "Flag to indicate if deleted items should be excluded", example = "false", name = "isNotDeleted")

    protected Collection<ResponseDto> getAll(

            @RequestParam(required = false, defaultValue = "true", name = "isNotDeleted") boolean isNotDeleted

    ) {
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
