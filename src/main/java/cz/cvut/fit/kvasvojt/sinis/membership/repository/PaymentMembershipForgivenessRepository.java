package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.PaymentMembershipForgiveness;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentMembershipForgivenessRepository extends JpaRepository<PaymentMembershipForgiveness, Long> {
    List<PaymentMembershipForgiveness> findByMembership_Member_Id(Long memberId);
}
