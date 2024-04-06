package cz.cvut.fit.kvasvojt.sinis.stuff.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.exception.NumberOfStuffAssigmentExceededMaximumException;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import cz.cvut.fit.kvasvojt.sinis.stuff.repository.StuffAssignmentRepositoryRecord;
import org.springframework.stereotype.Service;

@Service
public class StuffAssignmentService extends AbstractMemberService<StuffAssignment> {
    private final StuffAssignmentRepositoryRecord stuffAssignmentRepository;


    public StuffAssignmentService(StuffAssignmentRepositoryRecord stuffAssignmentRepository) {
        this.stuffAssignmentRepository = stuffAssignmentRepository;
    }

    @Override
    protected MemberRecordJpaRepository<StuffAssignment, Long> getRepository() {
        return this.stuffAssignmentRepository;
    }

    @Override
    public StuffAssignment create(StuffAssignment e) {

        if (this.stuffAssignmentRepository.countStuffAssignment(e.getMember(), e.getStuff()) >= e.getStuff().getMaxQuantityForOneMember()) {
            throw new NumberOfStuffAssigmentExceededMaximumException();
        }

        return super.create(e);
    }
}
