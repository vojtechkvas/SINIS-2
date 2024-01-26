package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.RoleService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.RoleDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.MemberRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;


public class AbstractController<Entity, Dto> {

    private final ModelMapper modelMapper;
    private final Class<Entity> entityClass;
    private final Class<Dto> dtoClass;

    AbstractController(ModelMapper modelMapper, Class<Entity> entityClass, Class<Dto> dtoClass) {
        this.modelMapper = modelMapper;
        this.entityClass = entityClass;
        this.dtoClass = dtoClass;
    }
    private Entity convertToEntity(Dto dto) {
        return modelMapper.map(dto, entityClass);
    }

    private Dto convertToDto(Entity entity) {
        return modelMapper.map(entity, dtoClass);
    }

    private List<Dto> convertManyToDTO(Iterable<Entity> entity) {
        return StreamSupport.stream(entity.spliterator(), false).toList()
                .stream()
                .map(this::convertToDto)
                .collect(toList());
    }
}
