package cz.cvut.fit.kvasvojt.sinis.stuff.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.MemberDoesNotHaveValidMembershipException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.business.MembershipTypeService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.exception.NumberOfStuffAssigmentExceededMaximumException;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import cz.cvut.fit.kvasvojt.sinis.stuff.repository.StuffAssignmentRepository;
import org.springframework.stereotype.Service;

@Service
public class StuffAssignmentService extends AbstractMemberService<StuffAssignment> {
    private final StuffAssignmentRepository stuffAssignmentRepository;
    private final MembershipTypeService membershipTypeService;


    public StuffAssignmentService(StuffAssignmentRepository stuffAssignmentRepository, MembershipTypeService membershipTypeService) {
        this.stuffAssignmentRepository = stuffAssignmentRepository;
        this.membershipTypeService = membershipTypeService;
    }

    @Override
    protected MemberRecordJpaRepository<StuffAssignment, Long> getRepository() {
        return this.stuffAssignmentRepository;
    }




    @Override
    public StuffAssignment create(StuffAssignment e) {

        if (!membershipTypeService.getCurrentValidMembershipTypes(e.getMember()).contains(MembershipTypeEnum.BASIC_MEMBERSHIP)) {
            throw new MemberDoesNotHaveValidMembershipException("Member has to own " + MembershipTypeEnum.BASIC_MEMBERSHIP);
        }

        if (this.stuffAssignmentRepository.countStuffAssignment(e.getMember(), e.getStuff()) >= e.getStuff().getMaxQuantityForOneMember()) {
            throw new NumberOfStuffAssigmentExceededMaximumException();
        }

        return super.create(e);
    }
}
