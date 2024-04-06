package cz.cvut.fit.kvasvojt.sinis.member.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.RoomAccommodation;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomAccommodationRepositoryRecord extends MemberRecordJpaRepository<RoomAccommodation, Long> {

    boolean existsByMemberIdAndDeletedAtIsNull(Long idMember);
}
