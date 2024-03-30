package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Address;
import cz.cvut.fit.kvasvojt.sinis.member.repository.AddressRepository;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
import org.springframework.stereotype.Service;

@Service
public class AddressService extends AbstractDeletedAndMemberService<Address> {
    private final AddressRepository addressRepository;

    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    @Override
    protected CreatedDeletedAndMemberJpaRepository<Address, Long> getRepository() {
        return this.addressRepository;
    }
}
