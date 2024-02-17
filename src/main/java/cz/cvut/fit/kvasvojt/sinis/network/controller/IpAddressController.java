package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.network.business.IpAddressService;
import cz.cvut.fit.kvasvojt.sinis.network.business.exception.DeviceIsAlreadyTaken;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.IPAddressGetDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.IPAddressPostDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.IpAddress;
import org.modelmapper.ModelMapper;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class IpAddressController extends MyModelMapper<IpAddress, IPAddressGetDto, IPAddressPostDto> {


    private final IpAddressService ipAddressService;

    IpAddressController(IpAddressService ipAddressService, ModelMapper modelMapper) {
         super(modelMapper);
        this.ipAddressService = ipAddressService;
    }


    @GetMapping("/ip-addresses")
    List<IPAddressGetDto> getAll() {
        return convertManyToDTO(ipAddressService.getAll());
    }


    @PostMapping("/ip-addresses")
    public ResponseEntity<?> create(@Validated @RequestBody IPAddressPostDto iPAddressPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        IpAddress newIpAddress = convertToEntity(iPAddressPostDto);
        try {
            newIpAddress = this.ipAddressService.create(newIpAddress);
        } catch (DataIntegrityViolationException e) {
            return new ResponseEntity<>(  "IP address already exist."  , HttpStatus.CONFLICT);
        }

        return new ResponseEntity<>(convertToDto(newIpAddress), HttpStatus.CREATED);
    }


    @Override
    protected Class<IpAddress> getEntityClass() {
        return IpAddress.class;
    }

    @Override
    protected Class<IPAddressGetDto> getDtoClass() {
        return IPAddressGetDto.class;
    }
}
