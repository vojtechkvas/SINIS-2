package cz.cvut.fit.kvasvojt.sinis.modules.payment.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.repository.MembershipTypeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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
    protected IdJpaRepository<MembershipType, Long> getRepository() {
        return this.membershipTypeRepository;
    }

    public MembershipType getByMembershipType(MembershipTypeEnum type) {
        return membershipTypeRepository.findByMembershipTypeEnum(type)
                .orElseThrow(() -> new MyEntityNotFoundException("MembershipType " + type + "not found."));
    }

    public List<MembershipType> getMembershipTypesBySum(int sum, Member member, Semester semester) {
        List<MembershipType> membershipTypeList = new ArrayList<>(Collections.emptyList());
        List<MembershipTypeEnum> alreadyOwnsMembershipTypeList = membershipTypeRepository.findActiveMembershipTypes(member, semester);

        int spend = 0;
        Optional<MembershipType> basicMembershipOptional = membershipTypeRepository.findByMembershipTypeEnum(MembershipTypeEnum.BASIC_MEMBERSHIP);
        if (basicMembershipOptional.isEmpty()) {
            return new ArrayList<>(Collections.emptyList());
        }

        if (!alreadyOwnsMembershipTypeList.contains(MembershipTypeEnum.BASIC_MEMBERSHIP)) {

            if (basicMembershipOptional.get().getPrice() > sum) {
                return membershipTypeList;

            } else if (sum == basicMembershipOptional.get().getPrice()) {
                membershipTypeList.add(basicMembershipOptional.get());

                return membershipTypeList;
            } else {

                membershipTypeList.add(basicMembershipOptional.get());
                spend += basicMembershipOptional.get().getPrice();
            }
        }


        if (
                !alreadyOwnsMembershipTypeList.contains(MembershipTypeEnum.SPORTS_MEMBERSHIP)
                        && (alreadyOwnsMembershipTypeList.contains(MembershipTypeEnum.BASIC_MEMBERSHIP)
                        || membershipTypeList.contains(basicMembershipOptional.get()))
        ) {

            Optional<MembershipType> sportMembershipOptional = membershipTypeRepository.findByMembershipTypeEnum(MembershipTypeEnum.SPORTS_MEMBERSHIP);
            if (sportMembershipOptional.isEmpty()) {
                return new ArrayList<>(Collections.emptyList());
            }

            if (sum == spend + sportMembershipOptional.get().getPrice()) {

                membershipTypeList.add(sportMembershipOptional.get());
                return membershipTypeList;
            }
            return new ArrayList<>(Collections.emptyList());
        }

        return membershipTypeList;
    }

    public List<MembershipTypeEnum> getCurrentValidMembershipTypes(Member member) {
        return membershipTypeRepository.findCurrentValidMemberships(member);
    }
}
