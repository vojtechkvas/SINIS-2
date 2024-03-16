package cz.cvut.fit.kvasvojt.sinis.fitness.repository;

import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.GymAccessLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GymAccessLogRepository extends JpaRepository<GymAccessLog, Long> {

    @Query("SELECT e FROM GymAccessLog e WHERE  " +
            " e.fitnessCard.member.idMember = :idMember "
    )
    Iterable<GymAccessLog> findByMemberId(Long idMember);

}
