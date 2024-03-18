package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.network.business.IpAddressService;
import cz.cvut.fit.kvasvojt.sinis.network.domain.IpAddress;
import cz.cvut.fit.kvasvojt.sinis.network.dto.IPAddressCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.dto.IPAddressResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IpAddressController extends MyModelMapper<IpAddress, IPAddressResponseDto, IPAddressCreateDto> {


    private final IpAddressService ipAddressService;

    public IpAddressController(IpAddressService ipAddressService, ModelMapper modelMapper) {
        super(modelMapper);
        this.ipAddressService = ipAddressService;
    }


    @GetMapping("/ip-addresses")
    @PreAuthorize("@networkAuthorization.isNetAdmin(authentication)")
    Iterable<IPAddressResponseDto> getAll() {
        return convertManyToDTO(ipAddressService.getAll());
    }


    @PostMapping("/ip-addresses")
    @PreAuthorize("@networkAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<?> create(@Validated @RequestBody IPAddressCreateDto iPAddressCreateDto) {

        IpAddress newIpAddress = convertToEntity(iPAddressCreateDto);

        newIpAddress = this.ipAddressService.create(newIpAddress);

        return new ResponseEntity<>(convertToDto(newIpAddress), HttpStatus.CREATED);
    }


    @Override
    protected Class<IpAddress> getEntityClass() {
        return IpAddress.class;
    }

    @Override
    protected Class<IPAddressResponseDto> getDtoClass() {
        return IPAddressResponseDto.class;
    }
}
