package cz.cvut.fit.kvasvojt.sinis.modules.network.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.IpAddressService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.IpAddress;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.IPAddressCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.IPAddressResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@Tag(name = "Network")
@RestController
public class IpAddressController extends AbstractModelMapperController<IpAddress, IPAddressResponseDto, IPAddressCreateDto> {


    private final IpAddressService ipAddressService;

    public IpAddressController(IpAddressService ipAddressService, ModelMapper modelMapper) {
        super(modelMapper);
        this.ipAddressService = ipAddressService;
    }

    @Operation(
            summary = "Get all ip address",
            description = "Get all ip address, possibly link to device"
    )
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/ip-addresses")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public Collection<IPAddressResponseDto> getAll() {
        return convertManyToDTO(ipAddressService.getAll());
    }

    @Operation(
            summary = "Create ip address",
            description = "Create ip address."
    )
    @ResponseStatus(HttpStatus.CREATED)
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"IpAddress already exist.\"}")))
    @PostMapping("/ip-addresses")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<IPAddressResponseDto> create(@Validated @RequestBody IPAddressCreateDto iPAddressCreateDto) {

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
