package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Address;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends CreatedDeletedJpaRepository<Address, Long> {
    Iterable<Address> findByMemberId(Long memberId);

    Iterable<Address> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
