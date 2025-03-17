package cz.cvut.fit.kvasvojt.sinis.modules.network.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.PortService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.SocketService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.SwitchService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Port;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.PortCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.PortResponseDto;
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
public class PortController extends AbstractDeleteController<Port, PortResponseDto, PortCreateDto> {

    private final PortService portService;
    private final SocketService socketService;
    private final SwitchService switchService;

    public PortController(ModelMapper modelMapper, PortService portService, SocketService socketService, SwitchService switchService) {
        super(modelMapper);
        this.portService = portService;
        this.socketService = socketService;
        this.switchService = switchService;
    }

    @Override
    @Operation(
            summary = "Get all ports",
            description = "This endpoint return all ports."
    )
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/ports")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<Page<PortResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }

    @Operation(
            summary = "Create port",
            description = "Create port and link it to switch and socket."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"Socket already has assigned port: flavie.net\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/ports")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<PortResponseDto> create(@Validated @RequestBody PortCreateDto portCreateDto, @AuthenticationPrincipal Member loginMember) {

        Port newPort = convertToEntity(portCreateDto, loginMember);

        newPort = this.portService.create(newPort);

        return new ResponseEntity<>(convertToDto(newPort), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete port",
            description = "This endpoint will soft delete port. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)

    @PatchMapping("/ports/{idPort}")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<PortResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                    @Parameter(description = "The id of the port to delete", example = "{{idPort}}", required = true) @PathVariable Long idPort,
                                                    @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idPort, loginMember);
    }

    @Override
    protected Port convertToEntity(PortCreateDto portCreateDto, Member createdBy) {

        Port newPort = super.convertToEntity(portCreateDto, createdBy);

        newPort.setSocket(socketService.getNotDeletedEntityById(portCreateDto.getIdSocket()));

        newPort.setSwitchEntity(switchService.getNotDeletedEntityById(portCreateDto.getIdSwitch()));


        return newPort;
    }


    @Override
    protected AbstractDeleteService<Port> getService() {
        return portService;
    }

    @Override
    protected Class<Port> getEntityClass() {
        return Port.class;
    }

    @Override
    protected Class<PortResponseDto> getDtoClass() {
        return PortResponseDto.class;
    }
}
