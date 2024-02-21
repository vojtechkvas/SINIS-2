package cz.cvut.fit.kvasvojt.sinis.printer.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.printer.business.ResourceService;
import cz.cvut.fit.kvasvojt.sinis.printer.business.exception.PriceForPrinterResourceHasGapException;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.ResourceGetDto;
import cz.cvut.fit.kvasvojt.sinis.printer.controller.dto.ResourcePostDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Resource;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ResourceController extends AbstractDeleteController<Resource, ResourceGetDto, ResourcePostDto> {

    private final ResourceService resourceService;

    ResourceController(ModelMapper modelMapper, ResourceService resourceService) {
        super(modelMapper);
        this.resourceService = resourceService;
    }

    @GetMapping("/printer-resources")
    List<ResourceGetDto> getAll(@RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(resourceService.readAll(isDeletionRequested));
    }

    @PostMapping("/printer-resources")
    public ResponseEntity<?> create(@Validated @RequestBody ResourcePostDto resourcePostDto, @AuthenticationPrincipal Member loginMember) {
        Resource newResource = convertToEntity(loginMember, resourcePostDto);

        newResource = this.resourceService.create(newResource);

        return new ResponseEntity<>(convertToDto(newResource), HttpStatus.CREATED);
    }


    protected Resource convertToEntity(Member createdBy, ResourcePostDto dto) {

        Resource newResource = modelMapper.map(dto, getEntityClass());
        newResource.setCreatedBy(createdBy);
        return newResource;
    }


    @Override
    @PatchMapping("/printer-resources/{printerResourceId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long printerResourceId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, printerResourceId, loginMember);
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
    protected Class<ResourceGetDto> getDtoClass() {
        return ResourceGetDto.class;
    }
}
