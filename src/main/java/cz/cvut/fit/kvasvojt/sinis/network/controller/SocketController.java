package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.RoomService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.business.SocketService;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.SocketResponseDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.SocketCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Socket;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class SocketController extends AbstractDeleteController<Socket, SocketResponseDto, SocketCreateDto> {

    private final SocketService socketService;
    private final RoomService roomService;

    public SocketController(ModelMapper modelMapper, SocketService socketService, RoomService roomService) {
        super(modelMapper);
        this.socketService = socketService;
        this.roomService = roomService;
    }

    @Override
    @GetMapping("/sockets")
    public Iterable<SocketResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @PostMapping("rooms/{roomId}/sockets")
    public ResponseEntity<?> create(@Validated @RequestBody SocketCreateDto socketCreateDto, @PathVariable Long roomId, @AuthenticationPrincipal Member loginMember) {

        Socket newSocket = convertToEntity(socketCreateDto, loginMember, roomId);

        newSocket = this.socketService.create(newSocket);

        return new ResponseEntity<>(convertToDto(newSocket), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/sockets/{socketId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long socketId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, socketId, loginMember);
    }


    private Socket convertToEntity(SocketCreateDto socketCreateDto, Member loginMember, Long roomId) {
        Socket newSocket = convertToEntity(socketCreateDto);
        newSocket.setCreatedBy(loginMember);
        newSocket.setRoom(roomService.getEntityById(roomId));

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
    protected AbstractDeletedService<Socket> getService() {
        return socketService;
    }
}
