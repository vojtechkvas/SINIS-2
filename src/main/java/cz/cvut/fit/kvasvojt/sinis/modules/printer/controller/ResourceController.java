package cz.cvut.fit.kvasvojt.sinis.modules.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.business.ResourceService;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.Resource;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.dto.ResourceCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.dto.ResourceResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "Printer")

@RestController
public class ResourceController extends AbstractDeleteController<Resource, ResourceResponseDto, ResourceCreateDto> {

    private final ResourceService resourceService;

    ResourceController(ModelMapper modelMapper, ResourceService resourceService) {
        super(modelMapper);
        this.resourceService = resourceService;
    }

    @Operation(
            summary = "Get all printer resources related to member",
            description = "This endpoint return printer resources related to member. Endpoint can filter out deleted printer resources."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/printer-resources")
    @PreAuthorize("@myAuthorization.isNetAdminOrAccountant(authentication)")
    public ResponseEntity<Page<ResourceResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }


    @Operation(
            summary = "Create printer resource",
            description = "Create printer resource."
    )
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/printer-resources")
    @PreAuthorize("@myAuthorization.isNetAdminOrAccountant(authentication)")
    public ResponseEntity<ResourceResponseDto> create(@Validated @RequestBody ResourceCreateDto resourceCreateDto, @AuthenticationPrincipal Member loginMember) {
        Resource newResource = convertToEntity(resourceCreateDto, loginMember);

        newResource = this.resourceService.create(newResource);

        return new ResponseEntity<>(convertToDto(newResource), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete printer resource",
            description = "This endpoint will soft delete printer resource. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/printer-resources/{idResource}")
    @PreAuthorize("@myAuthorization.isNetAdminOrAccountant(authentication)")
    public ResponseEntity<ResourceResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                        @Parameter(description = "The id of the PrinterResource to delete", example = "{{idResource}}", required = true) @PathVariable Long idResource,
                                                        @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idResource, loginMember);
    }

    @Override
    protected AbstractDeleteService<Resource> getService() {
        return resourceService;
    }

    @Override
    protected Class<Resource> getEntityClass() {
        return Resource.class;
    }

    @Override
    protected Class<ResourceResponseDto> getDtoClass() {
        return ResourceResponseDto.class;
    }
}
