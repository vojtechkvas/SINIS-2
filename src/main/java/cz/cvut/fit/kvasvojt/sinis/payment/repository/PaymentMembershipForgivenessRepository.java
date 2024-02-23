package cz.cvut.fit.kvasvojt.sinis.payment.repository;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMembershipForgiveness;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentMembershipForgivenessRepository extends MyInterfaceDeleteJpaRepository<PaymentMembershipForgiveness, Long> {
    List<PaymentMembershipForgiveness> findByMembership_Member_Id(Long memberId);
}
