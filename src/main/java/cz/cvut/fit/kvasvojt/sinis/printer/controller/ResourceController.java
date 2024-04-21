package cz.cvut.fit.kvasvojt.sinis.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.printer.business.ResourceService;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Resource;
import cz.cvut.fit.kvasvojt.sinis.printer.dto.ResourceCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.dto.ResourceResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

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
    public Collection<ResourceResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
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
            description = "This endpoint will soft delete printer resource. In another words it will fill attribute related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/printer-resources/{idPrinterResource}")
    @PreAuthorize("@myAuthorization.isNetAdminOrAccountant(authentication)")
    public ResponseEntity<ResourceResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                        @Parameter(description = "The ID of the PrinterResource to delete", example = "{{idPrinterResource}}", required = true)      @PathVariable Long idPrinterResource,
                                                        @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idPrinterResource, loginMember);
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
