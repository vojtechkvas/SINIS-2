package cz.cvut.fit.kvasvojt.sinis.modules.fitness.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.GymAccessLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface GymAccessLogRepository extends RecordableEntityJpaRepository<GymAccessLog, Long> {
    /*
        @Query("SELECT e FROM GymAccessLog e WHERE  " +
                " e.fitnessCard.member.idMember = :idMember "
        )

        Iterable<GymAccessLog> findGymAccessLogsByFitnessCard_Member_Id(Long fitnessCardMemberId, Pageable pageable);

     */
    @Query("SELECT e FROM GymAccessLog e WHERE e.fitnessCard.member.idMember = :idMember")
    Page<GymAccessLog> findGymAccessLogsByMemberId(@Param("idMember") Long idMember, Pageable pageable);

}
