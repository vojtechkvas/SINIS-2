package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.AssociateFaculty;
import cz.cvut.fit.kvasvojt.sinis.member.repository.AssociateFacultyRepositoryRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AssociateFacultyService extends AbstractMemberService<AssociateFaculty> {
    private final AssociateFacultyRepositoryRecord associateFacultyRepository;

    @Autowired
    public AssociateFacultyService(AssociateFacultyRepositoryRecord associateFacultyRepository) {
        this.associateFacultyRepository = associateFacultyRepository;
    }

    @Override
    protected MemberRecordJpaRepository<AssociateFaculty, Long> getRepository() {
        return this.associateFacultyRepository;
    }
}
