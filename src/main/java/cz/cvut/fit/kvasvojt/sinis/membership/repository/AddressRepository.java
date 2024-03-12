package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Address;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedAndMemberJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends CreatedDeletedAndMemberJpaRepository<Address, Long> {

}
