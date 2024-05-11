package cz.cvut.fit.kvasvojt.sinis.modules.fitness.repository;

import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.GymAccessLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface GymAccessLogRepository extends JpaRepository<GymAccessLog, Long> {

    @Query("SELECT e FROM GymAccessLog e WHERE  " +
            " e.fitnessCard.member.idMember = :idMember "
    )
    Iterable<GymAccessLog> findByMemberId(Long idMember);

}
