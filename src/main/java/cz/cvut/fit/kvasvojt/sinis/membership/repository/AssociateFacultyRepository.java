package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.AssociateFaculty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssociateFacultyRepository extends JpaRepository<AssociateFaculty, Long> {
    List<AssociateFaculty> findByMemberId(Long memberId);

}
