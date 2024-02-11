package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Faculty;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.FacultyRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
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
