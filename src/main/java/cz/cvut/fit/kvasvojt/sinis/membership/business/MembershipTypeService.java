package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.MembershipTypeRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MembershipTypeService extends AbstractService<MembershipType> {
    private MembershipTypeRepository membershipTypeRepository;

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


}
