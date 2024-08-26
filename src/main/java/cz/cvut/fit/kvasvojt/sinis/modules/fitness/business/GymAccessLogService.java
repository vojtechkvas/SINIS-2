package cz.cvut.fit.kvasvojt.sinis.modules.fitness.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.repository.GymAccessLogRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class GymAccessLogService extends AbstractService<GymAccessLog> {

    private final GymAccessLogRepository gymAccessLogRepository;


    public GymAccessLogService(GymAccessLogRepository gymAccessLogRepository) {
        this.gymAccessLogRepository = gymAccessLogRepository;
    }


    @Override
    protected JpaRepository<GymAccessLog, Long> getRepository() {
        return this.gymAccessLogRepository;
    }


    public Iterable<GymAccessLog> getByMemberId(Long idMember) {
        return gymAccessLogRepository.findByMemberId(idMember);
    }
}
