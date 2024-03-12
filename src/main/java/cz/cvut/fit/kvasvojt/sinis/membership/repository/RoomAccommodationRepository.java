package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoomAccommodation;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedAndMemberJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomAccommodationRepository extends CreatedDeletedAndMemberJpaRepository<RoomAccommodation, Long> {

    boolean existsByMemberIdAndDeletedAtIsNull(Long idMember);
}
