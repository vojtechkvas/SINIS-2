package cz.cvut.fit.kvasvojt.sinis.member.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.AssociateFaculty;
import org.springframework.stereotype.Repository;

@Repository
public interface AssociateFacultyRepository extends CreatedDeletedAndMemberJpaRepository<AssociateFaculty, Long> {

}
