package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.AssociateFaculty;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.AssociateFacultyRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AssociateFacultyService extends AbstractDeleteService<AssociateFaculty> {
    private final AssociateFacultyRepository associateFacultyRepository;

    @Autowired
    public AssociateFacultyService(AssociateFacultyRepository associateFacultyRepository) {
        this.associateFacultyRepository = associateFacultyRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<AssociateFaculty, Long> getRepository() {
        return this.associateFacultyRepository;
    }

    public Iterable<AssociateFaculty> getByMemberId(Long memberId) {
        return associateFacultyRepository.findByMemberId(memberId);
    }

    public Iterable<AssociateFaculty> getByMemberId(Long memberId, Boolean isNotDeleted) {
        if (isNotDeleted){
            return associateFacultyRepository.findByMemberIdAndDeletedAtIsNull(memberId);
        }else {
            return associateFacultyRepository.findByMemberId(memberId);
        }
    }

}
