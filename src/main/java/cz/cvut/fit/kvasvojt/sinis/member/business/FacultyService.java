package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Faculty;
import cz.cvut.fit.kvasvojt.sinis.member.repository.FacultyRepository;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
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

}
