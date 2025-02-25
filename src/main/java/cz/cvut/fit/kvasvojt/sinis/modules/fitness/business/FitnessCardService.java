package cz.cvut.fit.kvasvojt.sinis.modules.fitness.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.repository.FitnessCardRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.BlockAccessTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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


    public Page<FitnessCard> getAll(Pageable pageable, boolean isValid) {
        if (isValid) {
            return fitnessCardRepository.findValidCard(pageable, MembershipTypeEnum.SPORTS_MEMBERSHIP, BlockAccessTypeEnum.GYM_ACCESS);
        } else {
            return this.getAll(pageable);
        }
    }

    @Override
    public FitnessCard create(FitnessCard e) {

        if (fitnessCardRepository.existsByCardPrint(e.getCardPrint())) {
            throw new AttributeOfEntityTakenException("Card with CardPrint " + e.getCardPrint() + " already exist.");
        } else if (fitnessCardRepository.existsActiveCardByMember(e.getMember())) {
            throw new EntityAlreadyAssignedException("Member already owns valid fitness card.");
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
