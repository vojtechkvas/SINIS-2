package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.network.business.IpAddressService;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.network.domain.IpAddress;
import cz.cvut.fit.kvasvojt.sinis.network.dto.DeviceCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.dto.DeviceResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class DeviceController extends AbstractDeleteAndMemberController<Device, DeviceResponseDto, DeviceCreateDto> {


    private final IpAddressService ipAddressService;
    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService, ModelMapper modelMapper, MemberService memberService, IpAddressService ipAddressService) {
        super(modelMapper, memberService);
        this.deviceService = deviceService;
        this.ipAddressService = ipAddressService;
    }


    @GetMapping("/devices")
    @PreAuthorize("@networkAuthorization.isNetAdmin(authentication )")
    public Iterable<DeviceResponseDto> getValid(@RequestParam(required = false, defaultValue = "true") boolean isValid) {
        return convertManyToDTO(deviceService.getValid(isValid));
    }

    @Override
    @GetMapping("/members/{idMember}/devices")
    @PreAuthorize("@networkAuthorization.isNetAdminOrOwner(authentication, #idMember)")
    public Iterable<DeviceResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(idMember, isNotDeleted);
    }


    @PostMapping("/devices")
    @PreAuthorize("@networkAuthorization.isNetAdminOrOwner(authentication, #deviceCreateDto.getIdMember() )")
    public ResponseEntity<?> create(@Validated @RequestBody DeviceCreateDto deviceCreateDto, @AuthenticationPrincipal Member loginMember) {

        Device newDevice = convertToEntity(deviceCreateDto, loginMember);

        newDevice = this.deviceService.create(newDevice);

        return new ResponseEntity<>(convertToDto(newDevice), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/devices/{deviceId}")
    @PreAuthorize("@networkAuthorization.isNetAdminOrOwner(authentication, @deviceService.getEntityById(#deviceId).getMember().getIdMember())")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long deviceId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, deviceId, loginMember);
    }

    @Override
    protected AbstractDeletedAndMemberService<Device> getService() {
        return deviceService;
    }

    @Override
    protected Device convertToEntity(DeviceCreateDto deviceCreateDto, Member createdBy) {

        IpAddress ipAddress;
        if (deviceCreateDto.getIpv4() == null) {
            ipAddress = this.ipAddressService.getAvailable();
        } else {
            ipAddress = this.ipAddressService.getByIpv4(deviceCreateDto.getIpv4());
        }

        Device newDevice = super.convertToEntity(deviceCreateDto, createdBy);
        newDevice.setIpAddress(ipAddress);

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
