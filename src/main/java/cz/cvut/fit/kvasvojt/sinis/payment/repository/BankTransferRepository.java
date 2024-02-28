package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.BankTransfer;
import org.springframework.stereotype.Repository;

@Repository
public interface BankTransferRepository extends MyInterfaceDeleteJpaRepository<BankTransfer, Long> {

    boolean existsByBankTransactionIdAndDeletedAtIsNull(String bankTransactionId);
}
