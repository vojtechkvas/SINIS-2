package cz.cvut.fit.kvasvojt.sinis.fitness.business;

import cz.cvut.fit.kvasvojt.sinis.fitness.business.exception.FitnessCardIsAlreadyTaken;
import cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto.GymAccessLogPostDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.GymAccessLog;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.enums.FitnessReaderEnum;
import cz.cvut.fit.kvasvojt.sinis.fitness.repository.FitnessCardRepository;
import cz.cvut.fit.kvasvojt.sinis.fitness.repository.GymAccessLogRepository;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.Stuff;
import org.hibernate.ObjectNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Objects;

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

    /*
    public Iterable<GymAccessLog> readAll(Boolean isCardValid) {
        if (isCardValid) {
            return gymAccessLogRepository.findDeleted();
        } else {
            return super.getAll();
        }
    }

    public Iterable<GymAccessLog> readByMemberId(Long memberId, Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return gymAccessLogRepository.findByMemberIdDeleted(memberId);
        } else {
            return gymAccessLogRepository.findByMemberIdNotDeleted(memberId);
        }
    }
*/

    public Iterable<GymAccessLog> readByMemberId(Long memberId) {

        return gymAccessLogRepository.findByMemberId(memberId);

    }


    public GymAccessLog create(Member loginMember, GymAccessLogPostDto gymAccessLogPostDto, Member member) {


        FitnessCard fitnessCard = this.fitnessCardService.getActiveCardByMember(member).orElseThrow(
                () -> new NoSuchElementException("Member does not exist in the database.")
        );

        System.out.println(gymAccessLogPostDto.getCardPrint());
        System.out.println(!Objects.equals(gymAccessLogPostDto.getCardPrint(), fitnessCard.getCardPrint()));
        System.out.println(fitnessCard.getCardPrint());


        if (gymAccessLogPostDto.getCardPrint() != null && !gymAccessLogPostDto.getCardPrint().equals(fitnessCard.getCardPrint())) {
            throw new IllegalArgumentException("cardPrint is not equal to card which is own by member.");
        }

        gymAccessLogPostDto.setCardPrint(fitnessCard.getCardPrint());


        return create(loginMember, gymAccessLogPostDto);
    }


    public GymAccessLog create(Member loginMember, GymAccessLogPostDto gymAccessLogPostDto) {

        if (gymAccessLogPostDto.getCardPrint() == null) {
            throw new IllegalArgumentException("CardPrint cannot be null.");
        }

        FitnessCard fitnessCard = this.fitnessCardService.getByCardPrint(gymAccessLogPostDto.getCardPrint()).orElseThrow(
                () -> new NoSuchElementException("Card do not exist in the database.")
        );


        GymAccessLog gymAccessLog = new GymAccessLog(
                loginMember,
                gymAccessLogPostDto.getCreatedComment(),
                fitnessCard,
                gymAccessLogPostDto.getReader(),
                gymAccessLogPostDto.getEntryAt(),
                gymAccessLogPostDto.isEntry()

        );

        return this.create(gymAccessLog);
    }

    public GymAccessLog create(GymAccessLog e) {

/*
        if (valid membership ) {
            throw new  ();
        }
*/

        return super.create(e);
    }

}
