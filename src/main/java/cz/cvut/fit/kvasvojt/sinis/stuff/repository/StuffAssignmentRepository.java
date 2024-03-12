package cz.cvut.fit.kvasvojt.sinis.stuff.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedAndMemberJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface StuffAssignmentRepository extends CreatedDeletedAndMemberJpaRepository<StuffAssignment, Long> {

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
