package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.AssociateFaculty;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssociateFacultyRepository extends MyInterfaceDeleteJpaRepository<AssociateFaculty, Long> {
    List<AssociateFaculty> findByMemberId(Long memberId);

    Iterable<AssociateFaculty> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
