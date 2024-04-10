package cz.cvut.fit.kvasvojt.sinis.fitness.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.fitness.repository.FitnessCardRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.BlockAccessTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import org.springframework.stereotype.Service;

@Service
public class FitnessCardService extends AbstractMemberService<FitnessCard> {

    private final FitnessCardRepository fitnessCardRepository;


    public FitnessCardService(FitnessCardRepository fitnessCardRepository) {

        this.fitnessCardRepository = fitnessCardRepository;
    }


    @Override
    protected MemberRecordJpaRepository<FitnessCard, Long> getRepository() {
        return this.fitnessCardRepository;
    }


    public Iterable<FitnessCard> getAll(Boolean isCardForCardReader) {
        if (isCardForCardReader) {
            return fitnessCardRepository.findValidCard(MembershipTypeEnum.SPORTS_MEMBERSHIP, BlockAccessTypeEnum.GYM_ACCESS);
        } else {
            return this.getAll();
        }
    }

    public Iterable<FitnessCard> getByMemberId(Long idMember, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return fitnessCardRepository.findByMemberIdAndDeletedAtIsNull(idMember);
        } else {
            return fitnessCardRepository.findByMemberId(idMember);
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
                () -> new MyEntityNotFoundException("FitnessCard with cardPrint: " + cardPrint + " does not exist.")
        );
    }
}
