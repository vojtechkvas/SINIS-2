package cz.cvut.fit.kvasvojt.sinis.member.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.RoomAccommodation;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomAccommodationRepository extends CreatedDeletedAndMemberJpaRepository<RoomAccommodation, Long> {

    boolean existsByMemberIdAndDeletedAtIsNull(Long idMember);
}
