package cz.cvut.fit.kvasvojt.sinis.stuff.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.exception.NumberOfStuffAssigmentExceededMaximumException;
import cz.cvut.fit.kvasvojt.sinis.stuff.controller.dto.StuffAssignmentPostDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import cz.cvut.fit.kvasvojt.sinis.stuff.repository.StuffAssignmentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class StuffAssignmentService extends AbstractDeleteService<StuffAssignment> {
    private final StuffAssignmentRepository stuffAssignmentRepository;

    private final StuffService stuffService;

    public StuffAssignmentService(StuffAssignmentRepository stuffAssignmentRepository, StuffService stuffService) {
        this.stuffAssignmentRepository = stuffAssignmentRepository;

        this.stuffService = stuffService;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<StuffAssignment, Long> getRepository() {
        return this.stuffAssignmentRepository;
    }

    public Iterable<StuffAssignment> readByMemberId(Long memberId) {
        return stuffAssignmentRepository.findByMemberId(memberId);
    }


    public StuffAssignment create(Member loginMember, StuffAssignmentPostDto dto, Member memberAssign) {

        Stuff stuff = this.stuffService.readByType(dto.getStuff()).orElseThrow(
                () -> new EntityNotFoundException(dto.getStuff() + " does not exist in the database.")
        );

        StuffAssignment stuffAssignment = new
                StuffAssignment(
                loginMember,
                dto.getCreatedComment(),
                memberAssign,
                stuff
        );

        return create(stuffAssignment);
    }

    @Override
    public StuffAssignment create(StuffAssignment e) {

        if (this.stuffAssignmentRepository.countStuffAssignment(e.getMember(), e.getStuff()) >= e.getStuff().getMaxQuantityForOneMember()) {
            throw new NumberOfStuffAssigmentExceededMaximumException();
        }

        return super.create(e);
    }
}
