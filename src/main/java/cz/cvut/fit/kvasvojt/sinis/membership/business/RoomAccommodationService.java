package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoomAccommodation;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.RoomAccommodationRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class RoomAccommodationService extends AbstractDeleteService<RoomAccommodation> {

    private final RoomAccommodationRepository roomAccommodationRepository;

    public RoomAccommodationService(RoomAccommodationRepository roomAccommodationRepository) {
        this.roomAccommodationRepository = roomAccommodationRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<RoomAccommodation, Long> getRepository() {
        return this.roomAccommodationRepository;
    }

    public Iterable<RoomAccommodation> readByMemberId(Long memberId) {
        return roomAccommodationRepository.findByMemberId(memberId);
    }
}
