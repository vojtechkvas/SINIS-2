package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface RoleAssignmentRepository extends MyInterfaceDeleteJpaRepository<RoleAssignment, Long> {
    List<RoleAssignment> findByMemberId(Long memberId);

    boolean existsByMemberIdAndRoleIdAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(Long memberId, Long roleId);

    Iterable<RoleAssignment> findByMemberIdAndDeletedAtIsNull(Long memberId);
}
