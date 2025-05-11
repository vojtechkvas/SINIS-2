package cz.cvut.fit.kvasvojt.sinis.modules.network.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.DeviceCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.DeviceResponseDto;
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
public class DeviceController extends AbstractMemberController<Device, DeviceResponseDto, DeviceCreateDto> {


    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService, ModelMapper modelMapper, MemberService memberService) {
        super(modelMapper, memberService);
        this.deviceService = deviceService;
    }

    @Operation(
            summary = "Get device",
            description = "This endpoint return device. Endpoint can filter out invalid device."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/devices/{idDevice}")
    @PreAuthorize("@myAuthorization.isRegistrar(authentication)")
    public ResponseEntity<DeviceResponseDto> getById(
            @Parameter(description = "The id of the device", example = "{{idDevice}}", required = true) @PathVariable Long idDevice
    ) {
        return super.getById(idDevice);
    }


    @Operation(
            summary = "Get all devices",
            description = "This endpoint return devices. Endpoint can filter out invalid devices."
    )
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/devices")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication )")
    public ResponseEntity<Page<DeviceResponseDto>> getValid(

            @Parameter(description = "Flag to indicate if invalid devices should be filtered out", example = "false")
            @RequestParam(required = false, defaultValue = "true") boolean isValid,

            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        Page<Device> itemPage = deviceService.getValid(filterParams, pageable, isValid);
        Page<DeviceResponseDto> itemDTOPage = itemPage.map(this::convertToDto);
        return ResponseEntity.ok(itemDTOPage);
    }

    @Operation(
            summary = "Get all devices related to member",
            description = "This endpoint return devices related to member. Endpoint can filter out deleted devices."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/members/{idMember}/devices")
    @PreAuthorize("@myAuthorization.isRegistrarOrOwner(authentication, #idMember)")
    public ResponseEntity<Page<DeviceResponseDto>> getAllByMemberId(
            @PathVariable Long idMember,
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,

            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAllByMemberId(idMember, isNotDeleted, filterParams, pageable);
    }

    @Operation(
            summary = "Create devices",
            description = "Create devices and link it to member."
    )
    @ResponseStatus(HttpStatus.CREATED)
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"IPv4 147.32.110.20 is already taken.\"}")))
    @PostMapping("/devices")
    @PreAuthorize("@myAuthorization.isRegistrarOrOwner(authentication, #deviceCreateDto.getIdMember())")
    public ResponseEntity<DeviceResponseDto> create(@Validated @RequestBody DeviceCreateDto deviceCreateDto, @AuthenticationPrincipal Member loginMember) {

        Device newDevice = convertToEntity(deviceCreateDto, loginMember);

        newDevice = this.deviceService.create(newDevice);

        return new ResponseEntity<>(convertToDto(newDevice), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete device",
            description = "This endpoint will soft delete device. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/devices/{idDevice}")
    @PreAuthorize("@myAuthorization.isRegistrarOrOwner(authentication, @deviceService.getEntityById(#idDevice).getMember().getIdMember())")
    public ResponseEntity<DeviceResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                      @Parameter(description = "The id of the device to delete", example = "{{idDevice}}", required = true) @PathVariable Long idDevice,
                                                      @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idDevice, loginMember);
    }

    @Override
    protected AbstractMemberService<Device> getService() {
        return deviceService;
    }

    @Override
    protected Device convertToEntity(DeviceCreateDto deviceCreateDto, Member createdBy) {

        Device newDevice = super.convertToEntity(deviceCreateDto, createdBy);

        return newDevice;
    }

    @Override
    protected Class<Device> getEntityClass() {
        return Device.class;
    }

    @Override
    protected Class<DeviceResponseDto> getDtoClass() {
        return DeviceResponseDto.class;
    }
}
