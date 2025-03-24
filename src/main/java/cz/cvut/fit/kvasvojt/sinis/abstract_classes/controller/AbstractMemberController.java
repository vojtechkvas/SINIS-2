package cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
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

public abstract class AbstractMemberController<E extends RecordableMember, R, P extends MemberCreateDto> extends AbstractDeleteController<E, R, P> {


    protected final MemberService memberService;

    protected AbstractMemberController(ModelMapper modelMapper, MemberService memberService) {
        super(modelMapper);
        this.memberService = memberService;
    }

    @Parameters({
            @Parameter(name = "idMember", required = true, description = "ID of the member whose items are being retrieved"),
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
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 520 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    protected ResponseEntity<Page<R>> getAllByMemberId(
            @PathVariable Long idMember,
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        Page<E> itemPage = getService().getByMemberIdDeletable(idMember, isNotDeleted, filterParams, pageable);
        Page<R> itemDTOPage = itemPage.map(this::convertToDto);
        return ResponseEntity.ok(itemDTOPage);
    }


          /*
  //  @RequestParam(required = false, defaultValue = "true", name = "isNotDeleted")
    protected ResponseEntity<Page<R>> getAllByMemberId(
            @Parameter(required = false)
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable,
            @PathVariable Long idMember,
             boolean isNotDeleted) {

        Page<E> itemPage = getService().getByMemberId(pageable, idMember, isNotDeleted);
        Page<R> itemDTOPage = itemPage.map(this::convertToDto);
        return ResponseEntity.ok(itemDTOPage);


    }
  */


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
                                    name = "Filter by first name of member",
                                    summary = "Find only item related to specific member",
                                    value = "member_firstName=Adam"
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
        Page<E> itemPage = getService().getAllFilteredByMember(isNotDeleted, filterParams, pageable);
        Page<R> itemDTOPage = itemPage.map(this::convertToDto);
        return ResponseEntity.ok(itemDTOPage);
    }

    protected abstract AbstractMemberService<E> getService();

    @Override
    protected E convertToEntity(P dto, Member createdBy) {
        E entity = super.convertToEntity(dto, createdBy);
        entity.setMember(memberService.getEntityById(dto.getIdMember()));

        return entity;
    }
}
