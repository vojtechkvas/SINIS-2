package cz.cvut.fit.kvasvojt.sinis.network.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.RoomService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.network.business.SocketService;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.SocketGetDto;
import cz.cvut.fit.kvasvojt.sinis.network.controller.dto.SocketPostDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Socket;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SocketController extends AbstractDeleteController<Socket, SocketGetDto, SocketPostDto> {

    private final SocketService socketService;
    private final RoomService roomService;

    public SocketController(ModelMapper modelMapper, SocketService socketService, RoomService roomService) {
        super(modelMapper);
        this.socketService = socketService;
        this.roomService = roomService;
    }

    @GetMapping("/sockets")
    Iterable<SocketGetDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(socketService.getAllByDeletion(isNotDeleted));
    }


    @PostMapping("rooms/{roomId}/sockets")
    public ResponseEntity<?> create(@Validated @RequestBody SocketPostDto socketPostDto, @PathVariable Long roomId, @AuthenticationPrincipal Member loginMember) {

        Socket newSocket = convertToEntity(socketPostDto, loginMember, roomId);

        newSocket = this.socketService.create(newSocket);

        return new ResponseEntity<>(convertToDto(newSocket), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/sockets/{socketId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long socketId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, socketId, loginMember);
    }


    private Socket convertToEntity(SocketPostDto socketPostDto, Member loginMember, Long roomId) {
        Socket newSocket = convertToEntity(socketPostDto);
        newSocket.setCreatedBy(loginMember);
        newSocket.setRoom(roomService.getEntityById(roomId));

        return newSocket;
    }

    @Override
    protected Class<Socket> getEntityClass() {
        return Socket.class;
    }

    @Override
    protected Class<SocketGetDto> getDtoClass() {
        return SocketGetDto.class;
    }

    @Override
    protected AbstractDeletedService<Socket> getService() {
        return socketService;
    }
}
