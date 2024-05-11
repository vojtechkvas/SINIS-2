package cz.cvut.fit.kvasvojt.sinis.modules.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentAbstract;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends RecordableDeleteEntityJpaRepository<PaymentAbstract, Long> {

    @Query("SELECT e FROM PaymentAbstract e WHERE  " +
            " e.deletedAt IS NOT NULL  " +
            "   "

    )
    List<PaymentAbstract> findDeleted();

    @Query("SELECT e FROM PaymentAbstract e WHERE  " +
            " e.deletedAt IS  NULL  " +
            "   "
    )
    List<PaymentAbstract> findNotDeleted();
}
