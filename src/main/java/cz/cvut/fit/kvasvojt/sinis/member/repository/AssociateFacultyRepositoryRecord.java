package cz.cvut.fit.kvasvojt.sinis.member.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.AssociateFaculty;
import org.springframework.stereotype.Repository;

@Repository
public interface AssociateFacultyRepositoryRecord extends MemberRecordJpaRepository<AssociateFaculty, Long> {

}
