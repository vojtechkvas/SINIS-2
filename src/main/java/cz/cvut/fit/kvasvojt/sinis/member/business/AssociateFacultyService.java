package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.member.domain.AssociateFaculty;
import cz.cvut.fit.kvasvojt.sinis.member.repository.AssociateFacultyRepository;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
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
