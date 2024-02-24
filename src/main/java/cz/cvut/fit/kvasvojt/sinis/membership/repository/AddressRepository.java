package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Address;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AddressRepository extends MyInterfaceDeleteJpaRepository<Address, Long> {
    List<Address> findByMemberId(Long memberId);

    @Query("SELECT e FROM Address e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS NOT NULL AND e.deletedBy IS NOT NULL " +
            "AND e.deletedComment IS NOT NULL   "

    )
    List<Address> findByMemberIdDeleted(Long memberId);

    @Query("SELECT e FROM Address e WHERE  " +
            " e.member.idMember = :memberId " +
            "AND e.deletedAt IS  NULL AND e.deletedBy IS NULL " +
            "AND e.deletedComment IS  NULL   "
    )
    List<Address> findByMemberIdNotDeleted(Long memberId);

    Iterable<Address> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
