package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.business.BlockDeviceService;
import cz.cvut.fit.kvasvojt.sinis.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.BlockDeviceResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.BlockDeviceCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.BlockDevice;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class BlockDeviceController extends AbstractDeleteController<BlockDevice, BlockDeviceResponseDto, BlockDeviceCreateDto> {


    private final BlockDeviceService blockDeviceService;
    private final DeviceService deviceService;

    public BlockDeviceController(ModelMapper modelMapper, BlockDeviceService blockDeviceService, DeviceService deviceService) {
        super(modelMapper);
        this.blockDeviceService = blockDeviceService;
        this.deviceService = deviceService;
    }


    @Override
    @GetMapping("/block-devices")
    public Iterable<BlockDeviceResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @GetMapping("/devices/{netDeviceId}/block-devices")
    public Iterable<BlockDeviceResponseDto> getAllByMemberId(@PathVariable Long netDeviceId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(blockDeviceService.getByDeviceId(netDeviceId, isNotDeleted));
    }


    @PostMapping("/devices/{netDeviceId}/block-devices")
    public ResponseEntity<?> create(@Validated @RequestBody BlockDeviceCreateDto blockDeviceCreateDto, @PathVariable Long netDeviceId, @AuthenticationPrincipal Member loginMember) {
        Device device = this.deviceService.getEntityById(netDeviceId);

        BlockDevice newBlockDevice = convertToEntity(blockDeviceCreateDto, loginMember, device);

        newBlockDevice = this.blockDeviceService.create(newBlockDevice);

        return new ResponseEntity<>(convertToDto(newBlockDevice), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/block-devices/{blockDevicesId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long blockDevicesId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, blockDevicesId, loginMember);
    }

    @Override
    protected AbstractDeletedService<BlockDevice> getService() {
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

    protected BlockDevice convertToEntity(BlockDeviceCreateDto deviceCreateDto, Member createdBy, Device device) {
        BlockDevice newBlockDevice = convertToEntity(deviceCreateDto);
        newBlockDevice.setCreatedBy(createdBy);
        newBlockDevice.setDevice(device);

        return newBlockDevice;
    }

}
