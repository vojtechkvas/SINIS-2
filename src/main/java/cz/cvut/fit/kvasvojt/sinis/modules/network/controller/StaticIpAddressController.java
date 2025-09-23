package cz.cvut.fit.kvasvojt.sinis.modules.network.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.IpPoolService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.StaticIpAddressService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.IpPool;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.StaticIpAddress;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.StaticIpAddressCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.StaticIpAddressResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.StaticIpAddressUpdateDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "Network")
@RestController
public class StaticIpAddressController extends AbstractDeleteController<StaticIpAddress, StaticIpAddressResponseDto, StaticIpAddressCreateDto> {


    private final StaticIpAddressService staticIpAddressService;
    private final IpPoolService ipPoolService;

    public StaticIpAddressController(StaticIpAddressService staticIpAddressService, ModelMapper modelMapper, IpPoolService ipPoolService) {
        super(modelMapper);
        this.staticIpAddressService = staticIpAddressService;
        this.ipPoolService = ipPoolService;
    }

    @Operation(
            summary = "Get all ip address",
            description = "Get all ip address"
    )
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/static-ip-addresses")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    protected ResponseEntity<Page<StaticIpAddressResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }

    @Operation(
            summary = "Create ip address",
            description = "Create ip address."
    )
    @ResponseStatus(HttpStatus.CREATED)
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"IpAddress already exist.\"}")))
    @PostMapping("/static-ip-addresses")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<StaticIpAddressResponseDto> create(@Validated @RequestBody StaticIpAddressCreateDto iPAddressCreateDto, @AuthenticationPrincipal Member loginMember) {

        StaticIpAddress newIpAddress = convertToEntity(iPAddressCreateDto, loginMember);

        IpPool ipPool = ipPoolService.getEntityById(iPAddressCreateDto.getIdIpPool());

        newIpAddress.setIpPool(ipPool);

        newIpAddress = this.staticIpAddressService.create(newIpAddress);

        return new ResponseEntity<>(convertToDto(newIpAddress), HttpStatus.CREATED);
    }


    @Operation(
            summary = "Delete static-ip-addresses",
            description = "This endpoint will soft delete static-ip-addresses. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/static-ip-addresses/{idStaticIpAddress}")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<StaticIpAddressResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                               @Parameter(description = "The id of the block device to delete", example = "{{idStaticIpAddress}}", required = true) @PathVariable Long idStaticIpAddress,
                                                               @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idStaticIpAddress, loginMember);
    }

    @Operation(
            summary = "Make (not) assignable static-ip-addresses",
            description = "This endpoint will Make (not) assignable static-ip-addresses."
    )

    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/static-ip-addresses/{idStaticIpAddress}")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<StaticIpAddressResponseDto> makeAssignable(@Validated @RequestBody StaticIpAddressUpdateDto staticIpAddressUpdateDto,
                                                                     @Parameter(description = "The id of the block device to delete", example = "{{idStaticIpAddress}}", required = true) @PathVariable Long idStaticIpAddress,
                                                                     @AuthenticationPrincipal Member loginMember) {

        StaticIpAddress staticIpAddress = this.getService().getNotDeletedEntityById(idStaticIpAddress);
        staticIpAddress.setAssignable(staticIpAddressUpdateDto.isAssignable());

        return ResponseEntity.ok(convertToDto(staticIpAddress));
    }

    @Override
    protected Class<StaticIpAddress> getEntityClass() {
        return StaticIpAddress.class;
    }

    @Override
    protected Class<StaticIpAddressResponseDto> getDtoClass() {
        return StaticIpAddressResponseDto.class;
    }


    @Override
    protected AbstractDeleteService<StaticIpAddress> getService() {
        return staticIpAddressService;
    }
}
