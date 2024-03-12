package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoomAccommodation;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.RoomAccommodationRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedAndMemberJpaRepository;
import org.springframework.stereotype.Service;

@Service
public class RoomAccommodationService extends AbstractDeletedAndMemberService<RoomAccommodation> {

    private final RoomAccommodationRepository roomAccommodationRepository;

    public RoomAccommodationService(RoomAccommodationRepository roomAccommodationRepository) {
        this.roomAccommodationRepository = roomAccommodationRepository;
    }

    @Override
    protected CreatedDeletedAndMemberJpaRepository<RoomAccommodation, Long> getRepository() {
        return this.roomAccommodationRepository;
    }

    @Override
    public RoomAccommodation create(RoomAccommodation roomAccommodation) {

        if (roomAccommodationRepository.existsByMemberIdAndDeletedAtIsNull(roomAccommodation.getMember().getIdMember())) {
            throw new EntityAlreadyAssignedException("Member id = " + roomAccommodation.getMember().getIdMember() + " already has room.");
        }

        return super.create(roomAccommodation);
    }
}
