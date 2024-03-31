package cz.cvut.fit.kvasvojt.sinis.member.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Address;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends CreatedDeletedAndMemberJpaRepository<Address, Long> {

}
