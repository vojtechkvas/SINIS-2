package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.BankTransfer;
import org.springframework.stereotype.Repository;

@Repository
public interface BankTransferRepository extends RecordableDeleteEntityJpaRepository<BankTransfer, Long> {

    boolean existsByBankTransactionIdAndDeletedAtIsNull(String bankTransactionId);
}
