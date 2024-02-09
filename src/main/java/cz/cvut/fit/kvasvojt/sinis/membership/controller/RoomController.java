package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.RoomService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.RoomDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Room;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class RoomController extends AbstractController<Room, RoomDto, RoomDto> {

    private final RoomService roomService;

    RoomController(RoomService roomService, ModelMapper modelMapper) {
        super(modelMapper);
        this.roomService = roomService;
    }

    @GetMapping("/rooms")
    List<RoomDto> getAll() {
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

    @Override
    protected AbstractService<Room> getService() {
        return roomService;
    }
}
