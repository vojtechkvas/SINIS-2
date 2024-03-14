package cz.cvut.fit.kvasvojt.sinis.member.repository;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
}
