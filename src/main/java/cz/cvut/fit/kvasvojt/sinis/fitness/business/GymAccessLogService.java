package cz.cvut.fit.kvasvojt.sinis.fitness.business;

import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.GymAccessLogCreateDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.fitness.repository.GymAccessLogRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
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


    public Iterable<GymAccessLog> getByMemberId(Long memberId) {
        return gymAccessLogRepository.findByMemberId(memberId);
    }


    public GymAccessLog create(Member loginMember, GymAccessLogCreateDto gymAccessLogCreateDto, Member member) {

        FitnessCard fitnessCard = this.fitnessCardService.getActiveCardByMember(member);

        if (gymAccessLogCreateDto.getCardPrint() != null && !gymAccessLogCreateDto.getCardPrint().equals(fitnessCard.getCardPrint())) {
            throw new IllegalArgumentException("cardPrint is not equal to card which is own by member.");
        }
        gymAccessLogCreateDto.setCardPrint(fitnessCard.getCardPrint());

        return create(loginMember, gymAccessLogCreateDto);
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
