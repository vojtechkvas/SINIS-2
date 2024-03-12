package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.AssociateFaculty;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssociateFacultyRepository extends CreatedDeletedJpaRepository<AssociateFaculty, Long> {
    Iterable<AssociateFaculty> findByMemberId(Long memberId);

    Iterable<AssociateFaculty> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
