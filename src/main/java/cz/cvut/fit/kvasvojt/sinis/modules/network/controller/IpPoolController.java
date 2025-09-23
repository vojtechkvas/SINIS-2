package cz.cvut.fit.kvasvojt.sinis.modules.network.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.RoomService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.IpPoolService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.IpPool;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.IpPoolCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.IpPoolResponseDto;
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
public class IpPoolController extends AbstractDeleteController<IpPool, IpPoolResponseDto, IpPoolCreateDto> {

    private final IpPoolService ipPoolService;


    public IpPoolController(ModelMapper modelMapper, IpPoolService ipPoolService, RoomService roomService) {
        super(modelMapper);
        this.ipPoolService = ipPoolService;
        //  this.roomService = roomService;
    }

    @Operation(
            summary = "Get all ipPools",
            description = "This endpoint return all ipPools."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/ip-pools")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<Page<IpPoolResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }

    @Operation(
            summary = "Create ipPool",
            description = "Create ipPool"
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"IpPool already exist with name: gretchen.name\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/ip-pools")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<IpPoolResponseDto> create(@Validated @RequestBody IpPoolCreateDto ipPoolCreateDto, @AuthenticationPrincipal Member loginMember) {

        IpPool newIpPool = convertToEntity(ipPoolCreateDto, loginMember);

        newIpPool = this.ipPoolService.create(newIpPool);

        return new ResponseEntity<>(convertToDto(newIpPool), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete ipPool",
            description = "This endpoint will soft delete ipPool. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/ip-pools/{idIpPool}")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<IpPoolResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                      @Parameter(description = "The id of the ipPool to delete", example = "{{idIpPool}}", required = true) @PathVariable Long idIpPool,
                                                      @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idIpPool, loginMember);
    }


    @Override
    protected Class<IpPool> getEntityClass() {
        return IpPool.class;
    }

    @Override
    protected Class<IpPoolResponseDto> getDtoClass() {
        return IpPoolResponseDto.class;
    }

    @Override
    protected AbstractDeleteService<IpPool> getService() {
        return ipPoolService;
    }
}
