package cz.cvut.fit.kvasvojt.sinis.fitness.business;

import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.fitness.repository.FitnessCardRepository;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FitnessCardService extends AbstractDeleteService<FitnessCard> {

    private final FitnessCardRepository fitnessCardRepository;


    public FitnessCardService(FitnessCardRepository fitnessCardRepository) {

        this.fitnessCardRepository = fitnessCardRepository;
    }


    @Override
    protected MyInterfaceDeleteJpaRepository<FitnessCard, Long> getRepository() {
        return this.fitnessCardRepository;
    }


    public Iterable<FitnessCard> readAll(Boolean isCardForCardReader) {
        if (isCardForCardReader) {
            return fitnessCardRepository.findValidCard(MembershipTypeEnum.SPORTS_MEMBERSHIP);
        } else {
            return this.getAll();
        }
    }

    public Iterable<FitnessCard> readByMemberId(Long memberId, Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return fitnessCardRepository.findByMemberIdDeleted(memberId);
        } else {
            return fitnessCardRepository.findByMemberIdNotDeleted(memberId);
        }
    }


    public FitnessCard create(FitnessCard e) {

        if (fitnessCardRepository.existsByCardPrint(e.getCardPrint())) {
            throw new AttributeOfEntityTakenException("Card with CardPrint " + e.getCardPrint() + " already exist.");
        } else if (fitnessCardRepository.existsActiveCardByMember(e.getMember())) {
            throw new EntityAlreadyAssignedException("Member already has valid fitness card.");
        }

        return super.create(e);
    }


    public Optional<FitnessCard> getActiveCardByMember(Member member) {

        return fitnessCardRepository.findActiveCardByMember(member);

    }

    public Optional<FitnessCard> getByCardPrint(String cardPrint) {

        return fitnessCardRepository.findByCardPrint(cardPrint);

    }


}
