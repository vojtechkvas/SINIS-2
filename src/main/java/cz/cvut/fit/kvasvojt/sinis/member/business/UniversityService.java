package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.member.domain.University;
import cz.cvut.fit.kvasvojt.sinis.member.repository.UniversityRepository;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class UniversityService extends AbstractService<University> {
    private final UniversityRepository universityRepository;

    public UniversityService(UniversityRepository universityRepository) {
        this.universityRepository = universityRepository;
    }

    @Override
    protected JpaRepository<University, Long> getRepository() {
        return this.universityRepository;
    }

}
