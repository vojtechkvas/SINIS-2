package cz.cvut.fit.kvasvojt.sinis.modules.network.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.BlockDeviceService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.BlockDevice;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.BlockDeviceCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.BlockDeviceResponseDto;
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
public class BlockDeviceController extends AbstractDeleteController<BlockDevice, BlockDeviceResponseDto, BlockDeviceCreateDto> {


    private final BlockDeviceService blockDeviceService;
    private final DeviceService deviceService;

    public BlockDeviceController(ModelMapper modelMapper, BlockDeviceService blockDeviceService, DeviceService deviceService) {
        super(modelMapper);
        this.blockDeviceService = blockDeviceService;
        this.deviceService = deviceService;
    }


    @Operation(
            summary = "Get all block devices",
            description = "This endpoint return block devices. Endpoint can filter out deleted block devices."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/block-devices")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<Page<BlockDeviceResponseDto>> getAll(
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
    @GetMapping("/devices/{idDevice}/block-devices")
    @Parameter(description = "Flag to indicate if deleted items should be excluded", example = "false", name = "isNotDeleted")
    @Parameter(name = "idDevice", description = "The id of the Device", example = "{{idDevice}}")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, @deviceService.getEntityById(#idDevice).getMember().getIdMember() )")
    public ResponseEntity<Page<BlockDeviceResponseDto>> getAllByMemberId(
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.ASC)
            Pageable pageable,
            @PathVariable Long idDevice,
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {

        Page<BlockDevice> itemPage = blockDeviceService.getByDeviceId(pageable, idDevice, isNotDeleted);
        Page<BlockDeviceResponseDto> itemDTOPage = itemPage.map(this::convertToDto);
        return ResponseEntity.ok(itemDTOPage);

    }

    @Operation(
            summary = "Create block device",
            description = "Create block device and link it to device."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/block-devices")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, @deviceService.getEntityById(#blockDeviceCreateDto.getIdDevice()).getMember().getIdMember() )")
    public ResponseEntity<BlockDeviceResponseDto> create(@Validated @RequestBody BlockDeviceCreateDto blockDeviceCreateDto, @AuthenticationPrincipal Member loginMember) {


        BlockDevice newBlockDevice = convertToEntity(blockDeviceCreateDto, loginMember);
        newBlockDevice = this.blockDeviceService.create(newBlockDevice);

        return new ResponseEntity<>(convertToDto(newBlockDevice), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete block device",
            description = "This endpoint will soft delete block device. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/block-devices/{idBlockDevice}")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<BlockDeviceResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                           @Parameter(description = "The id of the block device to delete", example = "{{idBlockDevice}}", required = true) @PathVariable Long idBlockDevice,
                                                           @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idBlockDevice, loginMember);
    }

    @Override
    protected AbstractDeleteService<BlockDevice> getService() {
        return blockDeviceService;
    }

    @Override
    protected Class<BlockDevice> getEntityClass() {
        return BlockDevice.class;
    }

    @Override
    protected Class<BlockDeviceResponseDto> getDtoClass() {
        return BlockDeviceResponseDto.class;
    }

    @Override
    protected BlockDevice convertToEntity(BlockDeviceCreateDto deviceCreateDto, Member createdBy) {

        Device device = this.deviceService.getEntityById(deviceCreateDto.getIdDevice());

        BlockDevice newBlockDevice = super.convertToEntity(deviceCreateDto, createdBy);
        newBlockDevice.setDevice(device);

        return newBlockDevice;
    }

}
