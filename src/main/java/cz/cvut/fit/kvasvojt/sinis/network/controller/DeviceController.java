package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.*;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.network.business.DeviceService;
import cz.cvut.fit.kvasvojt.sinis.network.business.exception.DeviceIsAlreadyTaken;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.DeviceGetDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.DevicePostDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import org.hibernate.ObjectNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class DeviceController extends AbstractDeleteController<Device, DeviceGetDto, DevicePostDto> {


    private final DeviceService deviceService;
    private final MemberService memberService;
    private final CountryService countryService;

    DeviceController(DeviceService deviceService, ModelMapper modelMapper, MemberService memberService, CountryService countryService) {
        super(modelMapper);
        this.deviceService = deviceService;
        this.memberService = memberService;
        this.countryService = countryService;
    }


    @GetMapping("/devices")
    List<DeviceGetDto> getValid(@RequestParam(required = false, defaultValue = "true") boolean isValid) {
        return convertManyToDTO(deviceService.getValid(isValid));
    }

    @GetMapping("/members/{memberId}/devices")
    List<DeviceGetDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(deviceService.readByMemberId(memberId, isDeletionRequested));
    }


    @PostMapping("/members/{memberId}/devices")
    public ResponseEntity<?> create(@Validated @RequestBody DevicePostDto devicePostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {
        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }

        Device newDevice = convertToEntity(devicePostDto, loginMember, memberOptional.get());
        System.out.println(newDevice);
        try {
            newDevice = this.deviceService.create(newDevice, devicePostDto.getIpv4());
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (DeviceIsAlreadyTaken e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }


        return new ResponseEntity<>(convertToDto(newDevice), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/devices/{deviceId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long deviceId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, deviceId, loginMember);
    }

    @Override
    protected AbstractDeleteService<Device> getService() {
        return deviceService;
    }

    protected Device convertToEntity(DevicePostDto devicePostDto, Member createdBy, Member member) {
        Device newDevice = convertToEntity(devicePostDto);
        newDevice.setCreatedBy(createdBy);
        newDevice.setMember(member);

        return newDevice;
    }

    @Override
    protected Class<Device> getEntityClass() {
        return Device.class;
    }

    @Override
    protected Class<DeviceGetDto> getDtoClass() {
        return DeviceGetDto.class;
    }
}
