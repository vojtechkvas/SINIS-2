package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentMappingRepository extends MyInterfaceDeleteJpaRepository<PaymentMapping, Long> {
    @Query("SELECT e FROM PaymentMapping e WHERE  " +
            " e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<PaymentMapping> findDeleted();

    @Query("SELECT e FROM PaymentMapping e WHERE  " +
            " e.deletedAt IS NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<PaymentMapping> findNotDeleted();

    @Query("SELECT e FROM PaymentMapping e WHERE  " +
            " e.payment = :payment " +

            "AND e.deletedAt IS NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<PaymentMapping> findByPaymentNotDeleted(PaymentAbstract payment);


    @Query("SELECT pm FROM PaymentMapping pm   " +
            "LEFT JOIN Membership ms ON ms.paymentMapping = pm " +
            "LEFT JOIN Transaction t ON t.paymentMapping = pm " +
            "JOIN Member m ON ms.member = m " +

            "WHERE m.idMember = :memberId  "
    )
    Iterable<PaymentMapping> findByMemberId(Long memberId);


    @Query("SELECT pm FROM PaymentMapping pm   " +


            "LEFT JOIN Membership ms ON ms.paymentMapping = pm " +
            "LEFT JOIN Transaction t ON t.paymentMapping = pm " +
            "JOIN Member m ON ms.member = m " +

            "WHERE m.idMember = :memberId " +
            "AND pm.deletedAt IS NULL AND pm.deletedBy IS NULL " +
            "AND pm.deletedComment IS  NULL "
    )
    Iterable<PaymentMapping> findByMemberIdAndDeletedAtIsNull(Long memberId);

    @Query("SELECT pm FROM PaymentMapping pm   " +
            "WHERE pm.payment = :payment " +
            "AND pm.deletedAt IS NULL AND pm.deletedBy IS NULL " +
            "AND pm.deletedComment IS  NULL "
    )
    Optional<PaymentMapping> findActiveMapping(PaymentAbstract payment);
}
