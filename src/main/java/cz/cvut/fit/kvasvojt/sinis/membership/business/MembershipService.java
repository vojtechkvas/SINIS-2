package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.MemberAlreadyHasValidMembership;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.MembershipRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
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


    public Iterable<Membership> readByMemberId(Long memberId) {
        return membershipRepository.findByMemberId(memberId);
    }


    public List<Membership> creates(Member member, PaymentMapping paymentMapping, int sum) {
        List<Membership> membershipList = new java.util.ArrayList<>(Collections.emptyList());


        Optional<Semester> semesterOptional = semesterService.getCurrentSemesterForMapping();

        if (semesterOptional.isEmpty()) {
            System.out.println("Semester not found.");
            return membershipList;
        }

        for (MembershipType membershipType : membershipTypeService.getMembershipTypesBySum(sum)) {
            Membership Membership = new Membership(
                    member,
                    membershipType,
                    semesterOptional.get()

            );
            Membership.setPaymentMapping(paymentMapping);
            this.create(Membership);
        }

        return membershipList;
    }

    @Override
    public Membership create(Membership e) {

        if (this.existsMembership(e)) {
            throw new MemberAlreadyHasValidMembership();
        }

        return super.create(e);
    }

    @Override
    public Membership update(Membership e) {

        if (this.existsMembership(e)) {
            throw new MemberAlreadyHasValidMembership();
        }

        return super.update(e);
    }

    public boolean existsMembership(Membership e) {



      return  membershipRepository.existsMembershipPaymentMembershipForgivenessIsNull(
              e.getSemester(),
              e.getMembershipType(),
              e.getMember()
      ) || membershipRepository.existsMembershipPaymentMappingIsNull(
              e.getSemester(),
              e.getMembershipType(),
              e.getMember()
      );
          }
}
