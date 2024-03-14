package cz.cvut.fit.kvasvojt.sinis.member.business;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.member.repository.RoleRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.MyEntityNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleService extends AbstractService<Role> {
    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    protected JpaRepository<Role, Long> getRepository() {
        return this.roleRepository;
    }

    public Role getByType(RoleTypeEnum type) {
        return roleRepository.findByType(type).orElseThrow(
                () -> new MyEntityNotFoundException(type + " does not exist in the database.")
        );
    }





}
