package cz.cvut.fit.kvasvojt.sinis.modules.fitness.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.dto.GymAccessLogCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.repository.GymAccessLogRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class GymAccessLogService extends AbstractService<GymAccessLog> {

    private final GymAccessLogRepository gymAccessLogRepository;
    private final FitnessCardService fitnessCardService;


    public GymAccessLogService(GymAccessLogRepository gymAccessLogRepository, FitnessCardService fitnessCardService) {
        this.gymAccessLogRepository = gymAccessLogRepository;
        this.fitnessCardService = fitnessCardService;
    }


    @Override
    protected JpaRepository<GymAccessLog, Long> getRepository() {
        return this.gymAccessLogRepository;
    }


    public Iterable<GymAccessLog> getByMemberId(Long idMember) {
        return gymAccessLogRepository.findByMemberId(idMember);
    }


    public GymAccessLog create(Member loginMember, GymAccessLogCreateDto gymAccessLogCreateDto) {

        if (gymAccessLogCreateDto.getCardPrint() == null) {
            throw new IllegalArgumentException("CardPrint cannot be null.");
        }

        FitnessCard fitnessCard = this.fitnessCardService.getByCardPrint(gymAccessLogCreateDto.getCardPrint());

        GymAccessLog gymAccessLog = new GymAccessLog(
                loginMember,
                gymAccessLogCreateDto.getCreatedComment(),
                fitnessCard,
                gymAccessLogCreateDto.getReader(),
                gymAccessLogCreateDto.getEntryAt(),
                gymAccessLogCreateDto.isEntry()

        );

        return this.create(gymAccessLog);
    }
}
