package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Room;
import cz.cvut.fit.kvasvojt.sinis.member.repository.RoomRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;


@Service
public class RoomService extends AbstractService<Room> {
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    protected JpaRepository<Room, Long> getRepository() {
        return this.roomRepository;
    }

}
