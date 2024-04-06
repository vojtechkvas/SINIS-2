package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Address;
import cz.cvut.fit.kvasvojt.sinis.member.repository.AddressRepositoryRecord;
import org.springframework.stereotype.Service;

@Service
public class AddressService extends AbstractMemberService<Address> {
    private final AddressRepositoryRecord addressRepository;

    public AddressService(AddressRepositoryRecord addressRepository) {
        this.addressRepository = addressRepository;
    }

    @Override
    protected MemberRecordJpaRepository<Address, Long> getRepository() {
        return this.addressRepository;
    }
}
