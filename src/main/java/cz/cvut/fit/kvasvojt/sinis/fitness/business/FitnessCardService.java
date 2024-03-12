package cz.cvut.fit.kvasvojt.sinis.fitness.business;

import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.fitness.repository.FitnessCardRepository;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedAndMemberJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import org.springframework.stereotype.Service;

@Service
public class FitnessCardService extends AbstractDeletedAndMemberService<FitnessCard> {

    private final FitnessCardRepository fitnessCardRepository;


    public FitnessCardService(FitnessCardRepository fitnessCardRepository) {

        this.fitnessCardRepository = fitnessCardRepository;
    }


    @Override
    protected CreatedDeletedAndMemberJpaRepository<FitnessCard, Long> getRepository() {
        return this.fitnessCardRepository;
    }


    public Iterable<FitnessCard> getAll(Boolean isCardForCardReader) {
        if (isCardForCardReader) {
            return fitnessCardRepository.findValidCard(MembershipTypeEnum.SPORTS_MEMBERSHIP);
        } else {
            return this.getAll();
        }
    }

    public Iterable<FitnessCard> getByMemberId(Long memberId, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return fitnessCardRepository.findByMemberIdAndDeletedAtIsNull(memberId);
        } else {
            return fitnessCardRepository.findByMemberId(memberId);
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


    public FitnessCard getActiveCardByMember(Member member) {
        return fitnessCardRepository.findActiveCardByMember(member).orElseThrow(
                () -> new MyEntityNotFoundException("Member does not have activeCard.")
        );
    }

    public FitnessCard getByCardPrint(String cardPrint) {
        return fitnessCardRepository.findByCardPrintAndDeletedAtIsNull(cardPrint).orElseThrow(
                () -> new MyEntityNotFoundException("FitnessCard with cardPrint " + cardPrint + " does not exist.")
        );
    }
}
