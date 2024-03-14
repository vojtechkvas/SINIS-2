package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.DeviceResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.DeviceCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class DeviceController extends AbstractDeleteAndMemberController<Device, DeviceResponseDto, DeviceCreateDto> {


    private final DeviceService deviceService;
    private final MemberService memberService;

    public DeviceController(DeviceService deviceService, ModelMapper modelMapper, MemberService memberService) {
        super(modelMapper);
        this.deviceService = deviceService;
        this.memberService = memberService;
    }


    @GetMapping("/devices")
    public Iterable<DeviceResponseDto> getValid(@RequestParam(required = false, defaultValue = "true") boolean isValid) {
        return convertManyToDTO(deviceService.getValid(isValid));
    }

    @Override
    @GetMapping("/members/{memberId}/devices")
    public Iterable<DeviceResponseDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAllByMemberId(memberId, isNotDeleted);
    }


    @PostMapping("/members/{memberId}/devices")
    public ResponseEntity<?> create(@Validated @RequestBody DeviceCreateDto deviceCreateDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {
        Member member = this.memberService.getEntityById(memberId);

        Device newDevice = convertToEntity(deviceCreateDto, loginMember, member);

        newDevice = this.deviceService.create(newDevice, deviceCreateDto.getIpv4());

        return new ResponseEntity<>(convertToDto(newDevice), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/devices/{deviceId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long deviceId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, deviceId, loginMember);
    }

    @Override
    protected AbstractDeletedAndMemberService<Device> getService() {
        return deviceService;
    }

    protected Device convertToEntity(DeviceCreateDto deviceCreateDto, Member createdBy, Member member) {
        Device newDevice = convertToEntity(deviceCreateDto);
        newDevice.setCreatedBy(createdBy);
        newDevice.setMember(member);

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
