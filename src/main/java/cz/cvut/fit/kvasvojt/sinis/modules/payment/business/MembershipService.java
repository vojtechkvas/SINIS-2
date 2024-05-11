package cz.cvut.fit.kvasvojt.sinis.modules.payment.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.BlockAccessService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.repository.MembershipRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class MembershipService extends AbstractService<Membership> {
    private final MembershipRepository membershipRepository;
    private final MembershipTypeService membershipTypeService;
    private final BlockAccessService blockAccessService;
    private final SemesterService semesterService;

    public MembershipService(MembershipRepository membershipRepository, MembershipTypeService membershipTypeService, BlockAccessService blockAccessService, SemesterService semesterService) {
        this.membershipRepository = membershipRepository;
        this.membershipTypeService = membershipTypeService;
        this.blockAccessService = blockAccessService;
        this.semesterService = semesterService;
    }

    @Override
    protected JpaRepository<Membership, Long> getRepository() {
        return this.membershipRepository;
    }

    public Iterable<Membership> getByMemberId(Long idMember) {
        return membershipRepository.findByMemberId(idMember);
    }

    public Iterable<Membership> getByMemberId(Long idMember, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return membershipRepository.findByMemberIdAndDeletedAtIsNull(idMember);
        } else {
            return membershipRepository.findByMemberId(idMember);
        }
    }

    public List<Membership> createsFromPaymentMapping(Member member, PaymentMapping paymentMapping, int sum, Semester semester) {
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

        if (blockAccessService.isBlockByMembership(e.getMember())) {
            throw new EntityAlreadyAssignedException("Cannot create membership because user is block.");
        }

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

        return membershipRepository.existsMembership(
                e.getSemester(),
                e.getMembershipType(),
                e.getMember()
        );
    }
}
