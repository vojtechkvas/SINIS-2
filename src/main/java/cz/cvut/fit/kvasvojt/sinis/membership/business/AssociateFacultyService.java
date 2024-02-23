package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.AssociateFacultyRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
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

    public Iterable<AssociateFaculty> readByMemberId(Long memberId) {
        return associateFacultyRepository.findByMemberId(memberId);
    }


    public AssociateFaculty create(Member member, Faculty faculty, Member createdBy, String createdComment) {

        AssociateFaculty associateFaculty = new AssociateFaculty(
                createdBy, createdComment, member, faculty
        );

         associateFaculty =  create(associateFaculty);
        return associateFaculty ;
    }
}
