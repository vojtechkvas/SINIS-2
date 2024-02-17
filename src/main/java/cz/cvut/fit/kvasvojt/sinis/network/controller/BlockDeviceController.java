package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.network.business.BlockDeviceService;
import cz.cvut.fit.kvasvojt.sinis.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.BlockDeviceGetDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.BlockDevicePostDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.BlockDevice;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class BlockDeviceController extends AbstractDeleteController<BlockDevice, BlockDeviceGetDto, BlockDevicePostDto> {


    private final BlockDeviceService blockDeviceService;
    private final DeviceService deviceService;
    private final MemberService memberService;
    private final CountryService countryService;

    BlockDeviceController(ModelMapper modelMapper, BlockDeviceService blockDeviceService, DeviceService deviceService, MemberService memberService, CountryService countryService) {
        super(modelMapper);
        this.blockDeviceService = blockDeviceService;
        this.deviceService = deviceService;
        this.memberService = memberService;
        this.countryService = countryService;
    }


    @GetMapping("/block-devices")
    List<BlockDeviceGetDto> getAll() {
        return convertManyToDTO(blockDeviceService.getAll());
    }

    @GetMapping("/devices/{netDeviceId}/block-devices")
    List<BlockDeviceGetDto> getAllByMemberId(@PathVariable Long netDeviceId, @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(blockDeviceService.readByMemberId(netDeviceId, isDeletionRequested));
    }

    /*  */
    @PostMapping("/devices/{netDeviceId}/block-devices")
    public ResponseEntity<?> create(@Validated @RequestBody BlockDevicePostDto blockDevicePostDto, @PathVariable Long netDeviceId, @AuthenticationPrincipal Member loginMember) {
        Optional<Device> deviceOptional = this.deviceService.getById(netDeviceId);

        if (deviceOptional.isEmpty()) {
            return new ResponseEntity<>("Device not found with ID: " + netDeviceId, HttpStatus.NOT_FOUND);
        }

        BlockDevice newBlockDevice = convertToEntity(blockDevicePostDto, loginMember, deviceOptional.get());

        newBlockDevice = this.blockDeviceService.create(newBlockDevice);

        return new ResponseEntity<>(convertToDto(newBlockDevice), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/block-devices/{blockDevicesId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long blockDevicesId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, blockDevicesId, loginMember);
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
    protected Class<BlockDeviceGetDto> getDtoClass() {
        return BlockDeviceGetDto.class;
    }

    protected BlockDevice convertToEntity(BlockDevicePostDto devicePostDto, Member createdBy, Device device) {
        BlockDevice newBlockDevice = convertToEntity(devicePostDto);
        newBlockDevice.setCreatedBy(createdBy);
        newBlockDevice.setDevice(device);

        return newBlockDevice;
    }

}
