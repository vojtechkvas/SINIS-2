package cz.cvut.fit.kvasvojt.sinis.modules.member.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.University;
import cz.cvut.fit.kvasvojt.sinis.modules.member.repository.UniversityRepository;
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


    @Override
    public University create(University university) {

        if (universityRepository.existsByUniversityEn(university.getUniversityEn())) {
            throw new AttributeOfEntityTakenException("University already exist with this UniversityEn attribute.");
        }

        if (universityRepository.existsByUniversity(university.getUniversity())) {
            throw new AttributeOfEntityTakenException("University already exist with this University attribute.");
        }

        return super.create(university);
    }

}
