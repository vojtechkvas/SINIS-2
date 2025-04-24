package cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractRecordableEntityService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.Map;

public abstract class AbstractRecordableEntityController<E extends RecordableEntity, R, P> extends AbstractModelMapperController<E, R, P> {

    protected AbstractRecordableEntityController(ModelMapper modelMapper) {
        super(modelMapper);
    }

    @Operation(
            summary = "Get all items by paging",
            description = "Get all items by paging."
    )
    @Parameters({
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
    protected ResponseEntity<Page<R>> getAll(
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        Page<E> itemPage = getService().getALLFiltered(filterParams, pageable);
        Page<R> itemDTOPage = itemPage.map(this::convertToDto);
        return ResponseEntity.ok(itemDTOPage);
    }


    @Operation(
            summary = "Get item by id",
            description = "This endpoint return item selected by ID."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    protected ResponseEntity<R> getById(
            @Parameter(description = "The id of the item", example = "{{idItem}}", required = true) @PathVariable Long idUniversities
    ) {
        E itemPage = getService().getEntityById(idUniversities);
        return new ResponseEntity<>(convertToDto(itemPage), HttpStatus.OK);
    }


    protected E convertToEntity(P dto, Member createdBy) {
        E entity = convertToEntity(dto);
        entity.setCreatedBy(createdBy);

        return entity;
    }


    protected abstract AbstractRecordableEntityService<E> getService();
}
