package cz.cvut.fit.kvasvojt.sinis.modules.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Semester;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface SemesterRepository extends IdJpaRepository<Semester, Long> {


    @Query("SELECT  COUNT(s) > 0 FROM Semester s " +
            "WHERE " +

            "( " +
            "(:newSemesterStart BETWEEN s.startOfMappingPayment AND s.endOfMappingPayment) " +
            "OR (:newSemesterEnd BETWEEN s.startOfMappingPayment AND s.endOfMappingPayment) " +
            "OR (s.startOfMappingPayment BETWEEN :newSemesterStart AND :newSemesterEnd) " +
            "OR (s.endOfMappingPayment BETWEEN :newSemesterStart AND :newSemesterEnd) " +
            ") " +

            "AND (s.idSemester != :idSemester OR :idSemester IS NULL)")
    boolean hasTimeConflict(@Param("newSemesterStart") LocalDateTime newSemesterStart,
                            @Param("newSemesterEnd") LocalDateTime newSemesterEnd,
                            @Param("idSemester") Long idSemester

    );


    @Query("SELECT s FROM Semester s " +
            "WHERE s.startOfMappingPayment <= CURRENT_TIMESTAMP AND CURRENT_TIMESTAMP <= s.endOfMappingPayment"
    )
    Optional<Semester> findCurrentSemesterForMapping();
}
