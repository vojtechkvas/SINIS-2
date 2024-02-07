package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.PaymentMembershipForgivenessRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentMembershipForgivenessService extends CrudServiceImpl<PaymentMembershipForgiveness> {
    private final PaymentMembershipForgivenessRepository paymentMembershipForgivenessRepository;
    private final MembershipService membershipService;

    public PaymentMembershipForgivenessService(PaymentMembershipForgivenessRepository paymentMembershipForgivenessRepository, MembershipService membershipService) {
        this.paymentMembershipForgivenessRepository = paymentMembershipForgivenessRepository;
        this.membershipService = membershipService;
    }

    @Override
    protected JpaRepository<PaymentMembershipForgiveness, Long> getRepository() {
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

        membership.setPaymentMembershipForgiveness(paymentMembershipForgiveness);
        membershipService.update(membership);

        return paymentMembershipForgiveness;

    }

}
