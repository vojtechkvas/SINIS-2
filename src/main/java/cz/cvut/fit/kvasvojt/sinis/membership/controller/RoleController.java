package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.RoleService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.RoleDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Room;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

@RestController
public class RoleController extends AbstractController<Role, RoleDto, RoleDto> {

    private final RoleService roleService;

    RoleController(RoleService roleService, ModelMapper modelMapper) {
        super(modelMapper);
        this.roleService = roleService;
    }

    @GetMapping("/roles")
    List<RoleDto> getAll() {
        return convertManyToDTO(roleService.getAll());
    }

    @Override
    protected Class<Role> getEntityClass() {
        return Role.class;
    }

    @Override
    protected Class<RoleDto> getDtoClass() {
        return RoleDto.class;
    }

    @Override
    protected AbstractService<Role> getService() {
        return roleService;
    }

}
