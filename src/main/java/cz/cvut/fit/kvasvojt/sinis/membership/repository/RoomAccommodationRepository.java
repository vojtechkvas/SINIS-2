package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoomAccommodation;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomAccommodationRepository extends MyInterfaceDeleteJpaRepository<RoomAccommodation, Long> {

    List<RoomAccommodation> findByMemberId(Long memberId);

    Iterable<RoomAccommodation> findByMemberIdAndDeletedAtIsNull(Long memberId);

    boolean existsByMemberIdAndDeletedAtIsNull(Long idMember);
}
