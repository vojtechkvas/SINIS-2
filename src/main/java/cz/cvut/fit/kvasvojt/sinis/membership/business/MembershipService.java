package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.MembershipRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class MembershipService extends AbstractService<Membership> {
    private final MembershipRepository membershipRepository;

    public MembershipService(MembershipRepository membershipRepository) {
        this.membershipRepository = membershipRepository;
    }

    @Override
    protected JpaRepository<Membership, Long> getRepository() {
        return this.membershipRepository;
    }


    public Iterable<Membership> readByMemberId(Long memberId) {
        return membershipRepository.findByMemberId(memberId);
    }

}
