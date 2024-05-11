package cz.cvut.fit.kvasvojt.sinis.modules.payment.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.PaymentMembershipForgiveness;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.PaymentMembershipForgivenessCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.repository.PaymentMembershipForgivenessRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentMembershipForgivenessService extends AbstractDeleteService<PaymentMembershipForgiveness> {
    private final PaymentMembershipForgivenessRepository paymentMembershipForgivenessRepository;
    private final MembershipService membershipService;
    private final MembershipTypeService membershipTypeService;
    private final MemberService memberService;
    private final SemesterService semesterService;


    public PaymentMembershipForgivenessService(PaymentMembershipForgivenessRepository paymentMembershipForgivenessRepository, MembershipService membershipService, MembershipTypeService membershipTypeService, MemberService memberService, SemesterService semesterService) {
        this.paymentMembershipForgivenessRepository = paymentMembershipForgivenessRepository;
        this.membershipService = membershipService;
        this.membershipTypeService = membershipTypeService;
        this.memberService = memberService;
        this.semesterService = semesterService;
    }

    @Override
    protected RecordableDeleteEntityJpaRepository<PaymentMembershipForgiveness, Long> getRepository() {
        return this.paymentMembershipForgivenessRepository;
    }


    public Iterable<PaymentMembershipForgiveness> getByMembership_Member_Id(Long idMember) {
        return paymentMembershipForgivenessRepository.findByMembership_Member_Id(idMember);
    }

    public PaymentMembershipForgiveness create(PaymentMembershipForgivenessCreateDto paymentMembershipForgivenessCreateDto, Member loginMember) {

        Member member = this.memberService.getValidEntityById(paymentMembershipForgivenessCreateDto.getIdMember());
        Semester semester = this.semesterService.getEntityById(paymentMembershipForgivenessCreateDto.getIdSemester());
        MembershipType membershipType = this.membershipTypeService.getByMembershipType(paymentMembershipForgivenessCreateDto.getMembershipType());


        Membership newMembership = new Membership(member, membershipType, semester);
        newMembership = membershipService.create(newMembership);

        PaymentMembershipForgiveness paymentMembershipForgiveness = new PaymentMembershipForgiveness(loginMember, paymentMembershipForgivenessCreateDto.getCreatedComment(), newMembership);
        paymentMembershipForgiveness = create(paymentMembershipForgiveness);

        return paymentMembershipForgiveness;

    }

}
