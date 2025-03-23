package cz.cvut.fit.kvasvojt.sinis.modules.payment.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.repository.SemesterRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class SemesterService extends AbstractService<Semester> {
    private final SemesterRepository semesterRepository;

    public SemesterService(SemesterRepository semesterRepository) {
        this.semesterRepository = semesterRepository;
    }

    @Override
    protected IdJpaRepository<Semester, Long> getRepository() {
        return this.semesterRepository;
    }


    public boolean hasTimeConflict(Semester semester) {
        return semesterRepository.hasTimeConflict(semester.getStartOfMappingPayment(), semester.getEndOfMappingPayment(), semester.getIdSemester());
    }

    public Optional<Semester> getCurrentSemesterForMapping() {
        return semesterRepository.findCurrentSemesterForMapping();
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
            throw new TimeConflictException("Time conflict detected in mapping payment. Cannot update semester.");
        }
        return super.update(e);
    }

}
