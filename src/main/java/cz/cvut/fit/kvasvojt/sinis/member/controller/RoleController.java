package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.member.business.RoleService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.member.dto.RoleDto;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleController extends AbstractModelMapperController<Role, RoleDto, RoleDto> {

    private final RoleService roleService;

    RoleController(RoleService roleService, ModelMapper modelMapper) {
        super(modelMapper);
        this.roleService = roleService;
    }

    @GetMapping("/roles")
    Iterable<RoleDto> getAll() {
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
}
