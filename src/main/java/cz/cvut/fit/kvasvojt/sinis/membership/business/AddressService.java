package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Address;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.AddressRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;
import org.springframework.stereotype.Service;

@Service
public class AddressService extends AbstractDeletedService<Address> {
    private final AddressRepository addressRepository;

    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    @Override
    protected CreatedDeletedJpaRepository<Address, Long> getRepository() {
        return this.addressRepository;
    }


    public Iterable<Address> getByMemberId(Long memberId, Boolean isNotDeleted) {
        if (isNotDeleted){
            return addressRepository.findByMemberIdAndDeletedAtIsNull(memberId);
        }else {
            return addressRepository.findByMemberId(memberId);
        }
    }
}
