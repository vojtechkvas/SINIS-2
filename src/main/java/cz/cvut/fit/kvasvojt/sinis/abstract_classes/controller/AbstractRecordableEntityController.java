package cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractRecordableEntityService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableEntity;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import io.swagger.v3.oas.annotations.Operation;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

public abstract class AbstractRecordableEntityController<E extends RecordableEntity, R, P> extends AbstractModelMapperController<E, R, P> {

    protected AbstractRecordableEntityController(ModelMapper modelMapper) {
        super(modelMapper);
    }

    @Operation(
            summary = "Get all items by paging",
            description = "Get all items by paging."
    )
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    protected ResponseEntity<Page<R>> getAll(
            @PageableDefault(page = 10, size = 20, sort = "createdAt", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<E> itemPage = getService().getAll(pageable);
        Page<R> itemDTOPage = itemPage.map(this::convertToDto);
        return ResponseEntity.ok(itemDTOPage);
    }


    protected E convertToEntity(P dto, Member createdBy) {
        E entity = convertToEntity(dto);
        entity.setCreatedBy(createdBy);

        return entity;
    }


    protected abstract AbstractRecordableEntityService<E> getService();
}
