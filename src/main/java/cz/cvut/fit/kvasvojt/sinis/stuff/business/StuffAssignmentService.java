package cz.cvut.fit.kvasvojt.sinis.stuff.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.exception.NumberOfStuffAssigmentExceededMaximumException;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import cz.cvut.fit.kvasvojt.sinis.stuff.repository.StuffAssignmentRepository;
import org.springframework.stereotype.Service;

@Service
public class StuffAssignmentService extends AbstractDeletedAndMemberService<StuffAssignment> {
    private final StuffAssignmentRepository stuffAssignmentRepository;


    public StuffAssignmentService(StuffAssignmentRepository stuffAssignmentRepository) {
        this.stuffAssignmentRepository = stuffAssignmentRepository;
    }

    @Override
    protected CreatedDeletedAndMemberJpaRepository<StuffAssignment, Long> getRepository() {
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
