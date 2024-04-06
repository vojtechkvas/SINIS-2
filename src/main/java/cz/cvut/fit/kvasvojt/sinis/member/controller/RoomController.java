package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.member.business.RoomService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Room;
import cz.cvut.fit.kvasvojt.sinis.member.dto.RoomDto;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoomController extends AbstractModelMapperController<Room, RoomDto, RoomDto> {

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
