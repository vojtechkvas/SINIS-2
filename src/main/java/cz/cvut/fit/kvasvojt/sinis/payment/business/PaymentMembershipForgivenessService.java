package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.PaymentMembershipForgivenessRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMembershipForgiveness;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Semester;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentMembershipForgivenessService extends AbstractDeleteService<PaymentMembershipForgiveness> {
    private final PaymentMembershipForgivenessRepository paymentMembershipForgivenessRepository;
    private final MembershipService membershipService;

    public PaymentMembershipForgivenessService(PaymentMembershipForgivenessRepository paymentMembershipForgivenessRepository, MembershipService membershipService) {
        this.paymentMembershipForgivenessRepository = paymentMembershipForgivenessRepository;
        this.membershipService = membershipService;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<PaymentMembershipForgiveness, Long> getRepository() {
        return this.paymentMembershipForgivenessRepository;
    }


    public Iterable<PaymentMembershipForgiveness> readByMembership_Member_Id(Long memberId) {
        return paymentMembershipForgivenessRepository.findByMembership_Member_Id(memberId);
    }

    public PaymentMembershipForgiveness create(Member loginMember, String createdComment, Member member, MembershipType membershipType, Semester semester) {

        Membership membership = new Membership(member, membershipType, semester);
        membership = membershipService.create(membership);


        PaymentMembershipForgiveness paymentMembershipForgiveness = new PaymentMembershipForgiveness(loginMember, createdComment, membership);
        paymentMembershipForgiveness = create(paymentMembershipForgiveness);

        return paymentMembershipForgiveness;

    }

}
