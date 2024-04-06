package cz.cvut.fit.kvasvojt.sinis.printer.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Resource;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResourceRepository extends RecordableDeleteEntityJpaRepository<Resource, Long> {

    @Query("SELECT e FROM Resource e WHERE  " +
            " e.deletedAt IS NOT NULL  " +
            "   "

    )
    List<Resource> findDeleted();

    @Query("SELECT e FROM Resource e WHERE  " +
            " e.deletedAt IS  NULL  " +
            "   "
    )
    List<Resource> findNotDeleted();

    @Query("SELECT e FROM Resource e WHERE " +
            " e.deletedAt IS  NULL  " +
            " " +
            "AND e.type = :type " +
            "AND e != :resource "
    )
    List<Resource> findPossibleDeleteByTypeAndResource(PrinterResourceEnum type, Resource resource);

    @Query(" SELECT e FROM Resource e WHERE " +
            " e.deletedAt IS  NULL  " +
            "  " +
            " AND e.type = :type " +
            " AND e.priceBegin < CURRENT_TIMESTAMP AND CURRENT_TIMESTAMP < e.priceEnd " +
            " ORDER BY e.createdAt DESC " +
            " LIMIT 1 "
    )
    Optional<Resource> findCurrentType(PrinterResourceEnum type);

}
