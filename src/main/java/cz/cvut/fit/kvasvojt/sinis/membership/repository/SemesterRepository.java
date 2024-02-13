package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Semester;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.Optional;

@Repository
public interface SemesterRepository extends JpaRepository<Semester, Long> {
/*
    @Query("SELECT COUNT(s) > 0 FROM Semester s " +
            "WHERE s.startOfMappingPayment < :endOfMappingPayment " +
            "AND s.endOfMappingPayment > :startOfMappingPayment " +
            "AND s.idSemester != :currentSemesterId")
    boolean hasConflict(
            @Param("startOfMappingPayment") Date startOfMappingPayment,
            @Param("endOfMappingPayment") Date endOfMappingPayment,
            @Param("currentSemesterId") Long currentSemesterId
    );
*/
/*
    @Query("SELECT COUNT(s) > 0 FROM Semester s " +
            "WHERE s.startOfMappingPayment < :newSemester.endOfMappingPayment " +
            "AND s.endOfMappingPayment > :newSemester.startOfMappingPayment " +
            "AND s.idSemester != :newSemester.idSemester")
    boolean hasConflict(
            @Param("newSemester")  Semester newSemester
    );

    */
/*
    @Query("SELECT COUNT(s) > 0 FROM Semester s " +
            "WHERE s.startOfMappingPayment < :newSemester.endOfMappingPayment " +
            "AND s.endOfMappingPayment > :newSemester.startOfMappingPayment " +
            "AND s.idSemester != :newSemester.idSemester")
    boolean hasConflict(@Param("newSemester") Semester newSemester);
*/

    @Query("SELECT COUNT(s) > 0 FROM Semester s " +
            "WHERE ((s.startOfMappingPayment <= :#{#newSemester.endOfMappingPayment} AND :#{#newSemester.startOfMappingPayment} <= s.endOfMappingPayment )" +
            "OR     (:#{#newSemester.endOfMappingPayment} <= s.startOfMappingPayment AND :#{#newSemester.startOfMappingPayment} <= s.endOfMappingPayment )" +
            "OR     (s.startOfMappingPayment <= :#{#newSemester.endOfMappingPayment} AND s.endOfMappingPayment <= :#{#newSemester.startOfMappingPayment} ))" +

            "AND s.idSemester != :#{#newSemester.idSemester}")
    boolean hasTimeConflict(@Param("newSemester") Semester newSemester);

    @Query("SELECT s FROM Semester s " +
            "WHERE s.startOfMappingPayment <= CURRENT_TIMESTAMP AND CURRENT_TIMESTAMP <= s.endOfMappingPayment"
    )
    Optional<Semester> findCurrentSemesterForMapping();
}
