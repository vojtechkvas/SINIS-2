package cz.cvut.fit.kvasvojt.sinis.modules.stuff.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.StuffAssignment;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface StuffAssignmentRepository extends MemberRecordJpaRepository<StuffAssignment, Long> {

    @Query("SELECT COUNT(sa) " +
            "FROM StuffAssignment sa " +
            "WHERE sa.member = :member " +
            "AND sa.stuff = :stuff " +
            "AND sa.deletedAt IS NULL ")
    long countStuffAssignment(
            @Param("member") Member member,
            @Param("stuff") Stuff stuff
    );
}
