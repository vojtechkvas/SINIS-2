package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.RoomAccommodation;
import cz.cvut.fit.kvasvojt.sinis.member.repository.RoomAccommodationRepository;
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
            throw new EntityAlreadyAssignedException("Member with id = " + roomAccommodation.getMember().getIdMember() + " already has room.");
        }

        return super.create(roomAccommodation);
    }
}
