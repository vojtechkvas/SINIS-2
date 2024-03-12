package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.AssociateFaculty;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.AssociateFacultyRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedAndMemberJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AssociateFacultyService extends AbstractDeletedAndMemberService<AssociateFaculty> {
    private final AssociateFacultyRepository associateFacultyRepository;

    @Autowired
    public AssociateFacultyService(AssociateFacultyRepository associateFacultyRepository) {
        this.associateFacultyRepository = associateFacultyRepository;
    }

    @Override
    protected CreatedDeletedAndMemberJpaRepository<AssociateFaculty, Long> getRepository() {
        return this.associateFacultyRepository;
    }
}
