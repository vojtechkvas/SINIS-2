package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.RoleService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.RoleDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Role;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

@RestController
public class RoleController {

    private final RoleService roleService;
    private final ModelMapper modelMapper;

    RoleController(RoleService roleService, ModelMapper modelMapper) {
        this.roleService = roleService;
        this.modelMapper = modelMapper;
    }


    @GetMapping("/roles")
    List<RoleDto> getAll() {
        return convertManyToDTO(roleService.getAll());
    }


    private Role convertToEntity(RoleDto roleDto) {
        return modelMapper.map(roleDto, Role.class);
    }

    private RoleDto convertToDto(Role role) {
        return modelMapper.map(role, RoleDto.class);
    }

    private List<RoleDto> convertManyToDTO(Iterable<Role> nationality) {
        return StreamSupport.stream(nationality.spliterator(), false).toList()
                .stream()
                .map(this::convertToDto)
                .collect(toList());
    }
}
