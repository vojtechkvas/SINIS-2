package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Payment;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentMappingRepository extends MyInterfaceDeleteJpaRepository<PaymentMapping, Long> {

    /*
    List<PaymentMapping> findByMemberId(Long memberId);

    @Query("SELECT e FROM PaymentMapping e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<PaymentMapping> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM PaymentMapping e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<PaymentMapping> findByMemberIdNotDeleted(Long memberId);

*/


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
    List<PaymentMapping> findByPaymentNotDeleted(Payment payment);
}
