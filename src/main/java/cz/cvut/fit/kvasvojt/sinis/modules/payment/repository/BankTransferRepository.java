package cz.cvut.fit.kvasvojt.sinis.modules.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.BankTransfer;
import org.springframework.stereotype.Repository;

@Repository
public interface BankTransferRepository extends RecordableDeleteEntityJpaRepository<BankTransfer, Long> {

    boolean existsByBankTransactionIdAndDeletedAtIsNull(String bankTransactionId);
}
