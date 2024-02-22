package cz.cvut.fit.kvasvojt.sinis.payment.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.MembershipTypeRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class MembershipTypeService extends AbstractService<MembershipType> {
    private final MembershipTypeRepository membershipTypeRepository;

    public MembershipTypeService(MembershipTypeRepository membershipTypeRepository) {
        this.membershipTypeRepository = membershipTypeRepository;
    }

    @Override
    protected JpaRepository<MembershipType, Long> getRepository() {
        return this.membershipTypeRepository;
    }

    public MembershipType getByMembershipType(MembershipTypeEnum type) {
        return membershipTypeRepository.findByMembershipType(type)
                .orElseThrow(() -> new MyEntityNotFoundException("MembershipType " + type + "not found."));
    }

    public List<MembershipType> getMembershipTypesBySum(int sum, Member member, Semester semester) {
        List<MembershipType> membershipTypeList = new java.util.ArrayList<>(Collections.emptyList());
        List<MembershipTypeEnum> alreadyOwnsMembershipTypeList = membershipTypeRepository.findActiveMembershipTypes(member, semester);
        System.out.println(alreadyOwnsMembershipTypeList);

        int spend = 0;
        Optional<MembershipType> basicMembershipOptional = Optional.empty();
        if (!alreadyOwnsMembershipTypeList.contains(MembershipTypeEnum.BASIC_MEMBERSHIP)) {

            basicMembershipOptional = membershipTypeRepository.findByMembershipType(MembershipTypeEnum.BASIC_MEMBERSHIP);

            if (basicMembershipOptional.isEmpty() || basicMembershipOptional.get().getPrice() > sum) {

                System.out.println("(basicMembershipOptional.isEmpty() || basicMembershipOptional.get().getPrice() > sum) ");

                return membershipTypeList;
            } else if (sum == basicMembershipOptional.get().getPrice()) {
                membershipTypeList.add(basicMembershipOptional.get());
                System.out.println("sum == basicMembershipOptional.get().getPrice()");

                return membershipTypeList;
            } else if (basicMembershipOptional.get().getPrice() < sum) {
                System.out.println("(basicMembershipOptional.get().getPrice() < sum)");

                membershipTypeList.add(basicMembershipOptional.get());
                spend += basicMembershipOptional.get().getPrice();
            }
        }

        if (
                !alreadyOwnsMembershipTypeList.contains(MembershipTypeEnum.SPORTS_MEMBERSHIP)
                        && (alreadyOwnsMembershipTypeList.contains(MembershipTypeEnum.BASIC_MEMBERSHIP)
                        || membershipTypeList.contains(basicMembershipOptional.get()))
        ) {

            Optional<MembershipType> sportMembershipOptional = membershipTypeRepository.findByMembershipType(MembershipTypeEnum.SPORTS_MEMBERSHIP);
            if (sportMembershipOptional.isEmpty()) {
                System.out.println("MembershipTypeEnum found");

                return membershipTypeList;
            }

            if (sum == spend + sportMembershipOptional.get().getPrice()) {

                System.out.println("(sum == spend + sportMembershipOptional.get().getPrice())");

                membershipTypeList.add(sportMembershipOptional.get());
                return membershipTypeList;
            }
        }

        return membershipTypeList;
    }
}
