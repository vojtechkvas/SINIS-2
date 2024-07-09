package cz.cvut.fit.kvasvojt.sinis.modules.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentAbstract;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends RecordableDeleteEntityJpaRepository<PaymentAbstract, Long> {

}
