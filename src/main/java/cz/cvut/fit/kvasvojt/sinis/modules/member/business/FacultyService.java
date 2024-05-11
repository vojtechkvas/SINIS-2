package cz.cvut.fit.kvasvojt.sinis.modules.member.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Faculty;
import cz.cvut.fit.kvasvojt.sinis.modules.member.repository.FacultyRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class FacultyService extends AbstractService<Faculty> {
    private final FacultyRepository facultyRepository;

    public FacultyService(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    @Override
    protected JpaRepository<Faculty, Long> getRepository() {
        return this.facultyRepository;
    }

    @Override
    public Faculty create(Faculty faculty) {

        if (facultyRepository.existsByFacultyEnAndUniversity(faculty.getFacultyEn(), faculty.getUniversity())) {
            throw new AttributeOfEntityTakenException("FacultyEn already exist on University.");
        }

        if (facultyRepository.existsByFacultyAndUniversity(faculty.getFaculty(), faculty.getUniversity())) {
            throw new AttributeOfEntityTakenException("Faculty already exist on University.");
        }

        return super.create(faculty);
    }
}
