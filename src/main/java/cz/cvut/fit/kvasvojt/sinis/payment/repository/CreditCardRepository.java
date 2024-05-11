package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.CreditCard;
import org.springframework.stereotype.Repository;

@Repository
public interface CreditCardRepository extends RecordableDeleteEntityJpaRepository<CreditCard, Long> {

    boolean existsByMerchantIdAndDeletedAtIsNull(String merchantId);

    boolean existsByOrderIdAndDeletedAtIsNull(String orderId);

}
