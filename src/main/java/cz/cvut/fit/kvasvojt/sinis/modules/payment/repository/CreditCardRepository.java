package cz.cvut.fit.kvasvojt.sinis.modules.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.CreditCard;
import org.springframework.stereotype.Repository;

@Repository
public interface CreditCardRepository extends RecordableDeleteEntityJpaRepository<CreditCard, Long> {

    boolean existsByMerchantIdAndDeletedAtIsNull(String merchantId);

    boolean existsByOrderIdAndDeletedAtIsNull(String orderId);

    boolean existsByMerchantIdAndIdPaymentNot(String merchantId, Long idPayment);

    boolean existsByOrderIdAndIdPaymentNot(String orderId, Long idPayment);

}
