package cz.cvut.fit.kvasvojt.sinis.member.repository;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Faculty;
import cz.cvut.fit.kvasvojt.sinis.member.domain.University;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Long> {
    boolean existsByFacultyEnAndUniversity(String facultyEn, University university);

    boolean existsByFacultyAndUniversity(String faculty, University university);
}
