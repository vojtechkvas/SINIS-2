package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.SemesterRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;


@Service
public class SemesterService extends AbstractService<Semester> {
    private final SemesterRepository semesterRepository;

    public SemesterService(SemesterRepository semesterRepository) {
        this.semesterRepository = semesterRepository;
    }

    @Override
    protected JpaRepository<Semester, Long> getRepository() {
        return this.semesterRepository;
    }

}
