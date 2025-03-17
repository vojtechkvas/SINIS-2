package cz.cvut.fit.kvasvojt.sinis.modules.network.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.StaticIpAddressAssociatedService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.StaticIpAddressService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.StaticIpAddress;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.StaticIpAddressAssociated;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.StaticIpAddressAssociatedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.StaticIpAddressAssociatedResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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

@Tag(name = "Network")
@RestController
public class StaticIpAddressAssociatedController extends AbstractDeleteController<StaticIpAddressAssociated, StaticIpAddressAssociatedResponseDto, StaticIpAddressAssociatedCreateDto> {


    private final StaticIpAddressAssociatedService staticIpAddressAssociatedService;
    private final DeviceService deviceService;
    private final StaticIpAddressService staticIpAddressService;

    public StaticIpAddressAssociatedController(ModelMapper modelMapper, StaticIpAddressAssociatedService staticIpAddressAssociatedService, DeviceService deviceService, StaticIpAddressService staticIpAddressService) {
        super(modelMapper);
        this.staticIpAddressAssociatedService = staticIpAddressAssociatedService;
        this.deviceService = deviceService;
        this.staticIpAddressService = staticIpAddressService;
    }


    @Operation(
            summary = "Get all block devices",
            description = "This endpoint return block devices. Endpoint can filter out deleted block devices."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/static-ip-addresses-associated")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<Page<StaticIpAddressAssociatedResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }


    @Operation(
            summary = "Get all block devices related to device",
            description = "This endpoint return block devices related to device. Endpoint can filter out deleted block devices."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/devices/{idDevice}/static-ip-addresses-associated")
    @Parameter(description = "Flag to indicate if deleted items should be excluded", example = "false", name = "isNotDeleted")
    @Parameter(name = "idDevice", description = "The id of the Device", example = "{{idDevice}}")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, @deviceService.getEntityById(#idDevice).getMember().getIdMember() )")
    public ResponseEntity<Page<StaticIpAddressAssociatedResponseDto>> getAllByMemberId(
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.ASC)
            Pageable pageable,
            @PathVariable Long idDevice,
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {

        Page<StaticIpAddressAssociated> itemPage = staticIpAddressAssociatedService.getByDeviceId(pageable, idDevice, isNotDeleted);
        Page<StaticIpAddressAssociatedResponseDto> itemDTOPage = itemPage.map(this::convertToDto);
        return ResponseEntity.ok(itemDTOPage);

    }

    @Operation(
            summary = "Create block device",
            description = "Create block device and link it to device."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/static-ip-addresses-associated")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<StaticIpAddressAssociatedResponseDto> create(@Validated @RequestBody StaticIpAddressAssociatedCreateDto staticIpAddressAssociatedCreateDto, @AuthenticationPrincipal Member loginMember) {


        StaticIpAddressAssociated newStaticIpAddressAssociated = convertToEntity(staticIpAddressAssociatedCreateDto, loginMember);
        newStaticIpAddressAssociated = this.staticIpAddressAssociatedService.create(newStaticIpAddressAssociated);

        return new ResponseEntity<>(convertToDto(newStaticIpAddressAssociated), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete static-ip-addresses-associated",
            description = "This endpoint will soft delete static-ip-addresses-associated. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/static-ip-addresses-associated/{idStaticIpAddressAssociated}")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<StaticIpAddressAssociatedResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                                         @Parameter(description = "The id of the block device to delete", example = "{{idStaticIpAddressAssociated}}", required = true) @PathVariable Long idStaticIpAddressAssociated,
                                                                         @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idStaticIpAddressAssociated, loginMember);
    }

    @Override
    protected AbstractDeleteService<StaticIpAddressAssociated> getService() {
        return staticIpAddressAssociatedService;
    }

    @Override
    protected Class<StaticIpAddressAssociated> getEntityClass() {
        return StaticIpAddressAssociated.class;
    }

    @Override
    protected Class<StaticIpAddressAssociatedResponseDto> getDtoClass() {
        return StaticIpAddressAssociatedResponseDto.class;
    }

    @Override
    protected StaticIpAddressAssociated convertToEntity(StaticIpAddressAssociatedCreateDto staticIpAddressAssociatedCreateDto, Member createdBy) {

        Device device = this.deviceService.getNotDeletedEntityById(staticIpAddressAssociatedCreateDto.getIdDevice());
        StaticIpAddress staticIpAddress = this.staticIpAddressService.getNotDeletedEntityById(staticIpAddressAssociatedCreateDto.getIdStaticIpAddress());

        StaticIpAddressAssociated newStaticIpAddressAssociated = super.convertToEntity(staticIpAddressAssociatedCreateDto, createdBy);
        newStaticIpAddressAssociated.setDevice(device);
        newStaticIpAddressAssociated.setStaticIpAddress(staticIpAddress);

        return newStaticIpAddressAssociated;
    }

}
