package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.RoomService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.RoomDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Room;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RoomController extends MyModelMapper<Room, RoomDto, RoomDto> {

    private final RoomService roomService;

    RoomController(RoomService roomService, ModelMapper modelMapper) {
        super(modelMapper);
        this.roomService = roomService;
    }

    @GetMapping("/rooms")
    Iterable<RoomDto> getAll() {
        return convertManyToDTO(roomService.getAll());
    }

    @Override
    protected Class<Room> getEntityClass() {
        return Room.class;
    }

    @Override
    protected Class<RoomDto> getDtoClass() {
        return RoomDto.class;
    }
}
