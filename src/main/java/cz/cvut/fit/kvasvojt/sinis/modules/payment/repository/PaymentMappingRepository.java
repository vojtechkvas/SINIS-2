package cz.cvut.fit.kvasvojt.sinis.modules.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentMapping;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentMappingRepository extends RecordableDeleteEntityJpaRepository<PaymentMapping, Long> {
    @Query("SELECT e FROM PaymentMapping e WHERE  " +
            " e.deletedAt IS NOT NULL  " +
            "   "

    )
    List<PaymentMapping> findDeleted();

    @Query("SELECT e FROM PaymentMapping e WHERE  " +
            " e.deletedAt IS NULL  " +
            "   "
    )
    List<PaymentMapping> findNotDeleted();

    @Query("SELECT e FROM PaymentMapping e WHERE  " +
            " e.payment = :payment " +

            "AND e.deletedAt IS NULL  " +
            "   "
    )
    List<PaymentMapping> findByPaymentNotDeleted(PaymentAbstract payment);


    @Query("SELECT pm FROM PaymentMapping pm   " +
            "LEFT JOIN Membership ms ON ms.paymentMapping = pm " +
            "LEFT JOIN Transaction t ON t.paymentMapping = pm " +
            "JOIN Member m ON ms.member = m " +

            "WHERE m.idMember = :idMember  "
    )
    Iterable<PaymentMapping> findByMemberId(Long idMember);


    @Query("SELECT pm FROM PaymentMapping pm   " +


            "LEFT JOIN Membership ms ON ms.paymentMapping = pm " +
            "LEFT JOIN Transaction t ON t.paymentMapping = pm " +
            "JOIN Member m ON ms.member = m " +

            "WHERE m.idMember = :idMember " +
            "AND pm.deletedAt IS NULL  " +
            " "
    )
    Iterable<PaymentMapping> findByMemberIdAndDeletedAtIsNull(Long idMember);

    @Query("SELECT pm FROM PaymentMapping pm   " +
            "JOIN PaymentAbstract pa ON pm.payment = pa " +
            "WHERE pa = :payment " +
            "AND pm.deletedAt IS NULL  " +
            "AND pa.deletedAt IS NULL  "
    )
    Optional<PaymentMapping> findActiveMapping(PaymentAbstract payment);
}
