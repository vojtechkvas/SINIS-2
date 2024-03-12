package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import cz.cvut.fit.kvasvojt.sinis.network.business.IpAddressService;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.IPAddressGetDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.IPAddressPostDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.IpAddress;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class IpAddressController extends MyModelMapper<IpAddress, IPAddressGetDto, IPAddressPostDto> {


    private final IpAddressService ipAddressService;

    public IpAddressController(IpAddressService ipAddressService, ModelMapper modelMapper) {
        super(modelMapper);
        this.ipAddressService = ipAddressService;
    }


    @GetMapping("/ip-addresses")
    Iterable<IPAddressGetDto> getAll() {
        return convertManyToDTO(ipAddressService.getAll());
    }


    @PostMapping("/ip-addresses")
    public ResponseEntity<?> create(@Validated @RequestBody IPAddressPostDto iPAddressPostDto, @AuthenticationPrincipal Member loginMember) {

        IpAddress newIpAddress = convertToEntity(iPAddressPostDto);

        newIpAddress = this.ipAddressService.create(newIpAddress);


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
