package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.SemesterRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.Optional;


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


    public boolean hasTimeConflict(Semester semester) {
        return semesterRepository.hasTimeConflict(semester);
    }

    public Optional<Semester> getCurrentSemesterForMapping(     ) {

        return semesterRepository. findCurrentSemesterForMapping( );
    }

    @Override
    public Semester create(Semester e) {
        if (hasTimeConflict(e)) {
            throw new TimeConflictException("Time conflict detected in mapping payment. Cannot create semester.");
        }

        return super.create(e);
    }

    @Override
    public Semester update(Semester e) {
        if (hasTimeConflict(e)) {
            throw new TimeConflictException("Time conflict detected in mapping payment. Cannot create semester.");
        }
        return super.create(e);
    }

}
