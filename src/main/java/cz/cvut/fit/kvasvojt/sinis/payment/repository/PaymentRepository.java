package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends MyInterfaceDeleteJpaRepository<Payment, Long> {

    /*
    List<Payment> findByMemberId(Long memberId);

    @Query("SELECT e FROM Payment e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<Payment> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM Payment e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<Payment> findByMemberIdNotDeleted(Long memberId);

*/


    @Query("SELECT e FROM Payment e WHERE  " +
            " e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<Payment> findDeleted();

    @Query("SELECT e FROM Payment e WHERE  " +
            " e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<Payment> findNotDeleted( );




}
