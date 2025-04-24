package cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

public abstract class AbstractDeleteController<E extends RecordableDeleteEntity, R, P> extends AbstractRecordableEntityController<E, R, P> {

    protected AbstractDeleteController(ModelMapper modelMapper) {
        super(modelMapper);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "400",
                    content = @Content(schema = @Schema(example = "{\"deletedComment\": \"Delete comment cannot be blank.\"}"))),
            @ApiResponse(responseCode = "404",
                    content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 520 not found.\"}"))),
            @ApiResponse(responseCode = "409", description = "Entity already deleted",
                    content = @Content(mediaType = "application/json", schema = @Schema(example = "{\"message\": \"The entity has already been deleted.\"}")))
    })
    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(MyEntityNotFoundException.class)
    public ResponseEntity<R> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long id, @AuthenticationPrincipal Member loginMember) {

        E updateEntity = getService().getEntityById(id);
        updateEntity = getService().delete(loginMember, recordableDeleteEntityCreateDto.getDeletedComment(), updateEntity);

        return new ResponseEntity<>(convertToDto(updateEntity), HttpStatus.OK);
    }

    @Parameters({
            @Parameter(name = "isNotDeleted", required = false, description = "Filter to exclude deleted items when true", schema = @Schema(defaultValue = "true")),
            @Parameter(name = "filterParams"
                    ,
                    schema = @Schema(implementation = Object.class),
                    examples = {
                            @ExampleObject(
                                    name = "Filter by city and postal code",
                                    summary = "Find addresses in New York with postal code 10001",
                                    value = "city=New York&postalCode=10001"
                            ),
                            @ExampleObject(
                                    name = "Filter by address type",
                                    summary = "Find only shipping addresses",
                                    value = "addressType=SHIPPING"
                            ),
                            @ExampleObject(
                                    name = "Filter by creation date range",
                                    summary = "Find addresses created between specific dates",
                                    value = "createdAtFrom=2023-01-01&createdAtTo=2023-12-31"
                            )
                    }

                    , required = false, description = "Additional filter parameters as key-value pairs"),
            @Parameter(name = "pageable", required = false,
                    examples = {
                            @ExampleObject(
                                    name = "Default pagination",
                                    summary = "First page of 20 items sorted by creation date descending",
                                    value = "page=0&size=20&sort=createdAt,desc"
                            ),
                            @ExampleObject(
                                    name = "Custom page size",
                                    summary = "Second page with 50 items per page",
                                    value = "page=1&size=50&sort=createdAt,desc"
                            ),
                            @ExampleObject(
                                    name = "Sort by multiple fields",
                                    summary = "Sort by postal code ascending and then by city descending",
                                    value = "page=0&size=20&sort=postalCode,asc&sort=city,desc"
                            ),
                            @ExampleObject(
                                    name = "Sort by address type",
                                    summary = "Sort by address type and then by creation date",
                                    value = "page=0&size=20&sort=addressType,asc&sort=createdAt,desc"
                            )
                    },
                    description = "Pagination and sorting parameters with default sort by createdAt DESC", schema = @Schema(implementation = Pageable.class))
    })
    @ResponseStatus(HttpStatus.OK)
    @Parameter(description = "Flag to indicate if deleted items should be excluded", example = "false", name = "isNotDeleted")
    protected ResponseEntity<Page<R>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        Page<E> itemPage = getService().getALLDeletableFiltered(isNotDeleted, filterParams, pageable);
        Page<R> itemDTOPage = itemPage.map(this::convertToDto);
        return ResponseEntity.ok(itemDTOPage);
    }


    protected E convertToEntity(P dto, Member createdBy) {
        E entity = convertToEntity(dto);
        entity.setCreatedBy(createdBy);

        return entity;
    }


    protected abstract AbstractDeleteService<E> getService();
}
