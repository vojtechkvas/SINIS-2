package cz.cvut.fit.kvasvojt.sinis.member.repository;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByType(RoleTypeEnum type);

}
