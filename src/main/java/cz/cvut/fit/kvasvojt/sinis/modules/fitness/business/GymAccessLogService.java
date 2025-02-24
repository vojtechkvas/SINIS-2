package cz.cvut.fit.kvasvojt.sinis.modules.fitness.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractRecordableEntityService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.repository.GymAccessLogRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class GymAccessLogService extends AbstractRecordableEntityService<GymAccessLog> {

    private final GymAccessLogRepository gymAccessLogRepository;


    public GymAccessLogService(GymAccessLogRepository gymAccessLogRepository) {
        this.gymAccessLogRepository = gymAccessLogRepository;
    }


    @Override
    protected RecordableEntityJpaRepository<GymAccessLog, Long> getRepository() {
        return this.gymAccessLogRepository;
    }


    public Page<GymAccessLog> getByMemberId(Long idMember, Pageable pageable) {
        return gymAccessLogRepository.findGymAccessLogsByMemberId(idMember, pageable);
        //     return gymAccessLogRepository.findAll(    pageable);
    }
}
