package cz.cvut.fit.kvasvojt.sinis.modules.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentMembershipForgiveness;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentMembershipForgivenessRepository extends RecordableDeleteEntityJpaRepository<PaymentMembershipForgiveness, Long> {
    Iterable<PaymentMembershipForgiveness> findByMembershipMemberId(Long idMember);
}
