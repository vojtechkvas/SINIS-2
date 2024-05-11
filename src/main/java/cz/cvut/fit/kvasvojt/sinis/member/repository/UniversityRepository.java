package cz.cvut.fit.kvasvojt.sinis.member.repository;

import cz.cvut.fit.kvasvojt.sinis.member.domain.University;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UniversityRepository extends JpaRepository<University, Long> {
    boolean existsByUniversityEn(String universityEn);

    boolean existsByUniversity(String university);
}
