package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoomAccommodation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomAccommodationRepository extends JpaRepository<RoomAccommodation, Long> {

    List<RoomAccommodation> findByMemberId(Long memberId);
}
