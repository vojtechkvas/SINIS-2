package cz.cvut.fit.kvasvojt.sinis.stuff.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.exception.NumberOfStuffAssigmentExceededMaximumException;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import cz.cvut.fit.kvasvojt.sinis.stuff.repository.StuffAssignmentRepository;
import org.springframework.stereotype.Service;

@Service
public class StuffAssignmentService extends AbstractDeleteService<StuffAssignment> {
    private final StuffAssignmentRepository stuffAssignmentRepository;


    public StuffAssignmentService(StuffAssignmentRepository stuffAssignmentRepository) {
        this.stuffAssignmentRepository = stuffAssignmentRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<StuffAssignment, Long> getRepository() {
        return this.stuffAssignmentRepository;
    }

    public Iterable<StuffAssignment> getByMemberId(Long memberId) {
        return stuffAssignmentRepository.findByMemberId(memberId);
    }

    public Iterable<StuffAssignment> getByMemberId(Long memberId, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return stuffAssignmentRepository.findByMemberIdAndDeletedAtIsNull(memberId);
        } else {
            return stuffAssignmentRepository.findByMemberId(memberId);
        }
    }

    @Override
    public StuffAssignment create(StuffAssignment e) {

        if (this.stuffAssignmentRepository.countStuffAssignment(e.getMember(), e.getStuff()) >= e.getStuff().getMaxQuantityForOneMember()) {
            throw new NumberOfStuffAssigmentExceededMaximumException();
        }

        return super.create(e);
    }
}
