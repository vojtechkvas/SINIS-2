package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.CreditCard;
import org.springframework.stereotype.Repository;

@Repository
public interface CreditCardRepository extends CreatedDeletedJpaRepository<CreditCard, Long> {

}
