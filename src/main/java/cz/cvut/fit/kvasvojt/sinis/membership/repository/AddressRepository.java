package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Address;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AddressRepository extends MyInterfaceDeleteJpaRepository<Address, Long> {
    Iterable<Address> findByMemberId(Long memberId);

    Iterable<Address> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
