package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentAbstract;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends MyInterfaceDeleteJpaRepository<PaymentAbstract, Long> {

    @Query("SELECT e FROM PaymentAbstract e WHERE  " +
            " e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<PaymentAbstract> findDeleted();

    @Query("SELECT e FROM PaymentAbstract e WHERE  " +
            " e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<PaymentAbstract> findNotDeleted();
}
