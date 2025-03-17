package cz.cvut.fit.kvasvojt.sinis.modules.network.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.RoomService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.SocketService;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.Socket;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.SocketCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.dto.SocketResponseDto;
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
public class SocketController extends AbstractDeleteController<Socket, SocketResponseDto, SocketCreateDto> {

    private final SocketService socketService;
    private final RoomService roomService;

    public SocketController(ModelMapper modelMapper, SocketService socketService, RoomService roomService) {
        super(modelMapper);
        this.socketService = socketService;
        this.roomService = roomService;
    }

    @Operation(
            summary = "Get all sockets",
            description = "This endpoint return all sockets."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/sockets")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<Page<SocketResponseDto>> getAll(
            @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted,
            @RequestParam(required = false) Map<String, String> filterParams,
            @PageableDefault(page = 0, size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return super.getAll(isNotDeleted, filterParams, pageable);
    }

    @Operation(
            summary = "Create socket",
            description = "Create socket"
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"Socket already exist with name: gretchen.name\"}")))
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/sockets")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<SocketResponseDto> create(@Validated @RequestBody SocketCreateDto socketCreateDto, @AuthenticationPrincipal Member loginMember) {

        Socket newSocket = convertToEntity(socketCreateDto, loginMember);

        newSocket = this.socketService.create(newSocket);

        return new ResponseEntity<>(convertToDto(newSocket), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Delete socket",
            description = "This endpoint will soft delete socket. In another words it will fill attributes related to deletion."
    )
    @Override
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/sockets/{idSocket}")
    @PreAuthorize("@myAuthorization.isNetAdmin(authentication)")
    public ResponseEntity<SocketResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto,
                                                      @Parameter(description = "The id of the socket to delete", example = "{{idSocket}}", required = true) @PathVariable Long idSocket,
                                                      @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idSocket, loginMember);
    }

    @Override
    protected Socket convertToEntity(SocketCreateDto socketCreateDto, Member loginMember) {
        Socket newSocket = super.convertToEntity(socketCreateDto, loginMember);

        newSocket.setRoom(roomService.getEntityById(socketCreateDto.getIdRoom()));

        return newSocket;
    }

    @Override
    protected Class<Socket> getEntityClass() {
        return Socket.class;
    }

    @Override
    protected Class<SocketResponseDto> getDtoClass() {
        return SocketResponseDto.class;
    }

    @Override
    protected AbstractDeleteService<Socket> getService() {
        return socketService;
    }
}
