package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.MembershipTypeRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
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

    public Optional<MembershipType> readByMembershipType(MembershipTypeEnum type) {
        return membershipTypeRepository.findByMembershipType(type);
    }

    public List<MembershipType> getMembershipTypesBySum(int sum) {
        List<MembershipType> membershipTypeList = new java.util.ArrayList<>(Collections.emptyList());

        Optional<MembershipType> basicMembershipOptional = membershipTypeRepository.findByMembershipType(MembershipTypeEnum.BASIC_MEMBERSHIP);

        if (basicMembershipOptional.isEmpty() || basicMembershipOptional.get().getPrice() > sum) {
            return membershipTypeList;
        } else if (sum == basicMembershipOptional.get().getPrice()) {
            membershipTypeList.add(basicMembershipOptional.get());
            return membershipTypeList;
        }


        Optional<MembershipType> sportMembershipOptional = membershipTypeRepository.findByMembershipType(MembershipTypeEnum.SPORTS_MEMBERSHIP);
        if (sportMembershipOptional.isEmpty()) {
            return membershipTypeList;
        }

        if (sum == basicMembershipOptional.get().getPrice() + sportMembershipOptional.get().getPrice()) {
            membershipTypeList.add(basicMembershipOptional.get());
            membershipTypeList.add(sportMembershipOptional.get());
            return membershipTypeList;
        }


        return membershipTypeList;
    }

}
