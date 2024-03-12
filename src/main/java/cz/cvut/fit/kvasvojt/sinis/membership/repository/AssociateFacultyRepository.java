package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.AssociateFaculty;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedAndMemberJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssociateFacultyRepository extends CreatedDeletedAndMemberJpaRepository<AssociateFaculty, Long> {

}
