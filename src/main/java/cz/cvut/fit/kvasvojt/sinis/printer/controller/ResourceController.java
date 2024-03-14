package cz.cvut.fit.kvasvojt.sinis.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.business.ResourceService;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.ResourceResponseDto;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.ResourceCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Resource;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class ResourceController extends AbstractDeleteController<Resource, ResourceResponseDto, ResourceCreateDto> {

    private final ResourceService resourceService;

    ResourceController(ModelMapper modelMapper, ResourceService resourceService) {
        super(modelMapper);
        this.resourceService = resourceService;
    }

    @Override
    @GetMapping("/printer-resources")
    public Iterable<ResourceResponseDto> getAll( @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @PostMapping("/printer-resources")
    public ResponseEntity<?> create(@Validated @RequestBody ResourceCreateDto resourceCreateDto, @AuthenticationPrincipal Member loginMember) {
        Resource newResource = convertToEntity(resourceCreateDto, loginMember );

        newResource = this.resourceService.create(newResource);

        return new ResponseEntity<>(convertToDto(newResource), HttpStatus.CREATED);
    }



    @Override
    @PatchMapping("/printer-resources/{printerResourceId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long printerResourceId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, printerResourceId, loginMember);
    }

    @Override
    protected AbstractDeletedService<Resource> getService() {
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
