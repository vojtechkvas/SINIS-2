package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.BankTransfer;
import org.springframework.stereotype.Repository;

@Repository
public interface BankTransferRepository extends CreatedDeletedJpaRepository<BankTransfer, Long> {

    boolean existsByBankTransactionIdAndDeletedAtIsNull(String bankTransactionId);
}
