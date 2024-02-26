package cz.cvut.fit.kvasvojt.sinis.payment.business;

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
import java.util.Optional;

@Service
public class MembershipService extends AbstractService<Membership> {
    private final MembershipRepository membershipRepository;

    private final MembershipTypeService membershipTypeService;
    private final SemesterService semesterService;


    public MembershipService(MembershipRepository membershipRepository, MembershipTypeService membershipTypeService, SemesterService semesterService) {
        super();
        this.membershipRepository = membershipRepository;
        this.membershipTypeService = membershipTypeService;
        this.semesterService = semesterService;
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


    public List<Membership> createsFromPayment(Member member, PaymentMapping paymentMapping, int sum) {
        List<Membership> membershipList = new java.util.ArrayList<>(Collections.emptyList());


        Optional<Semester> semesterOptional = semesterService.getCurrentSemesterForMapping();

        if (semesterOptional.isEmpty()) {
            System.out.println("Semester not found.");
            return membershipList;
        }

        for (MembershipType membershipType : membershipTypeService.getMembershipTypesBySum(sum, member, semesterOptional.get())) {
            Membership membership = new Membership(
                    member,
                    membershipType,
                    semesterOptional.get()

            );
            membership.setPaymentMapping(paymentMapping);
            this.create(membership);
            membershipList.add(membership);
        }

        return membershipList;
    }

    @Override
    public Membership create(Membership e) {

        if (this.existsMembership(e)) {
            throw new EntityAlreadyAssignedException("Cannot create membership because user already has valid membership.");
        }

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

        return !membershipRepository.existsValidCurrent(
                e.getSemester(),
                e.getMembershipType(),
                e.getMember()
        ).isEmpty();
    }
}
