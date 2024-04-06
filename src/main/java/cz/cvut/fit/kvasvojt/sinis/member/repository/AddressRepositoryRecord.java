package cz.cvut.fit.kvasvojt.sinis.member.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Address;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepositoryRecord extends MemberRecordJpaRepository<Address, Long> {

}
