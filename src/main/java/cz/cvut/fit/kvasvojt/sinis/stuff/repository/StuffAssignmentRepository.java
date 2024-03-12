package cz.cvut.fit.kvasvojt.sinis.stuff.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface StuffAssignmentRepository extends CreatedDeletedJpaRepository<StuffAssignment, Long> {
    Iterable<StuffAssignment> findByMemberId(Long memberId);

    @Query("SELECT COUNT(sa) " +
            "FROM StuffAssignment sa " +
            "WHERE sa.member = :member " +
            "AND sa.stuff = :stuff " +
            "AND sa.deletedAt IS NULL " +
            " " +
            "")
    long countStuffAssignment(
            @Param("member") Member member,
            @Param("stuff") Stuff stuff
    );

    Iterable<StuffAssignment> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
