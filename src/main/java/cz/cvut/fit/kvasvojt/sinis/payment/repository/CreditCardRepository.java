package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.CreditCard;
import org.springframework.stereotype.Repository;

@Repository
public interface CreditCardRepository extends MyInterfaceDeleteJpaRepository<CreditCard, Long> {

}
