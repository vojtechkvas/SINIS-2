package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.AddressRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class AddressService extends AbstractDeleteService<Address> {
    private final AddressRepository addressRepository;

    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<Address, Long> getRepository() {
        return this.addressRepository;
    }


    public Iterable<Address> readByMemberId(Long memberId, Boolean isDeletionRequested) {
        System.out.println( "isDeletionRequested" );
        if (isDeletionRequested){
            return addressRepository.findByMemberIdDeleted(memberId);
        }else {
            return addressRepository.findByMemberIdNotDeleted(memberId);
        }
    }
}
