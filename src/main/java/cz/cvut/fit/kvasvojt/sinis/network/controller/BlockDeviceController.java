package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.network.business.BlockDeviceService;
import cz.cvut.fit.kvasvojt.sinis.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.network.domain.BlockDevice;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.network.dto.BlockDeviceCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.dto.BlockDeviceResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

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
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public Collection<BlockDeviceResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @GetMapping("/devices/{idNetDevice}/block-devices")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, @deviceService.getEntityById(#idNetDevice).getMember().getIdMember() )")
    public Collection<BlockDeviceResponseDto> getAllByMemberId(@PathVariable Long idNetDevice, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(blockDeviceService.getByDeviceId(idNetDevice, isNotDeleted));
    }


    @PostMapping("/block-devices")
    @PreAuthorize("@myAuthorization.isNetAdminOrOwner(authentication, @deviceService.getEntityById(#blockDeviceCreateDto.getIdDevice()).getMember().getIdMember() )")
    public ResponseEntity<BlockDeviceResponseDto> create(@Validated @RequestBody BlockDeviceCreateDto blockDeviceCreateDto, @AuthenticationPrincipal Member loginMember) {


        BlockDevice newBlockDevice = convertToEntity(blockDeviceCreateDto, loginMember);
        newBlockDevice = this.blockDeviceService.create(newBlockDevice);

        return new ResponseEntity<>(convertToDto(newBlockDevice), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/block-devices/{blockDevicesId}")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<BlockDeviceResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long blockDevicesId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, blockDevicesId, loginMember);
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

    protected BlockDevice convertToEntity(BlockDeviceCreateDto deviceCreateDto, Member createdBy) {

        Device device = this.deviceService.getEntityById(deviceCreateDto.getIdDevice());

        BlockDevice newBlockDevice = super.convertToEntity(deviceCreateDto, createdBy);
        newBlockDevice.setDevice(device);

        return newBlockDevice;
    }

}
