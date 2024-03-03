package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.BlockMembershipService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.MembershipRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class MembershipService extends AbstractService<Membership> {
    private final MembershipRepository membershipRepository;

    private final MembershipTypeService membershipTypeService;
    private final BlockMembershipService blockMembershipService;


    public MembershipService(MembershipRepository membershipRepository, MembershipTypeService membershipTypeService, BlockMembershipService blockMembershipService) {
        super();
        this.membershipRepository = membershipRepository;
        this.membershipTypeService = membershipTypeService;
        this.blockMembershipService = blockMembershipService;
    }

    @Override
    protected JpaRepository<Membership, Long> getRepository() {
        return this.membershipRepository;
    }


    public Iterable<Membership> getByMemberId(Long memberId) {
        return membershipRepository.findByMemberId(memberId);
    }

    public Iterable<Membership> getByMemberId(Long memberId, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return membershipRepository.findByMemberIdAndDeletedAtIsNull(memberId);
        } else {
            return membershipRepository.findByMemberId(memberId);
        }
    }


    public List<Membership> createsFromPayment(Member member, PaymentMapping paymentMapping, int sum, Semester semester) {
        List<Membership> membershipList = new java.util.ArrayList<>(Collections.emptyList());

        for (MembershipType membershipType : membershipTypeService.getMembershipTypesBySum(sum, member, semester)) {
            Membership membership = new Membership(
                    member,
                    membershipType,
                    semester
            );

            membership.setPaymentMapping(paymentMapping);
            this.create(membership);
            membershipList.add(membership);
        }

        return membershipList;
    }

    @Override
    public Membership create(Membership e) {


        System.out.println("  Membership create( 000000000 ");

        if (blockMembershipService.isBlockByMembership(e.getMember())) {
            throw new EntityAlreadyAssignedException("Cannot create membership because user is block.");
        }
        System.out.println("  Membership create( 1111 ");
        if (this.existsMembership(e)) {
            System.out.println("  Membership create( 22222 ");
            throw new EntityAlreadyAssignedException("Cannot create membership because user already has valid membership.");
        }
        System.out.println("  Membership create(  end ");
        return super.create(e);
    }

    @Override
    public Membership update(Membership e) {

        if (this.existsMembership(e)) {
            throw new EntityAlreadyAssignedException("Cannot create membership because user already has valid membership.");
        }

        return super.update(e);
    }

    public boolean existsMembership(Membership e) {

        return   /*false;
         */
                membershipRepository.existsMembership(
                e.getSemester(),
                e.getMembershipType(),
                e.getMember()
        );

    }
}
