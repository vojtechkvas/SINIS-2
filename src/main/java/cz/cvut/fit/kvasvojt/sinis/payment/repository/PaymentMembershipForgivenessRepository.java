package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMembershipForgiveness;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentMembershipForgivenessRepository extends RecordableDeleteEntityJpaRepository<PaymentMembershipForgiveness, Long> {
    List<PaymentMembershipForgiveness> findByMembership_Member_Id(Long idMember);
}
