package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.member.business.UniversityService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.University;
import cz.cvut.fit.kvasvojt.sinis.member.dto.UniversityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.dto.UniversityResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@Tag(name = "Member" )
@RestController
public class UniversityController extends AbstractModelMapperController<University, UniversityResponseDto, UniversityCreateDto> {

    private final UniversityService universityService;

    UniversityController(UniversityService universityService, ModelMapper modelMapper) {
        super(modelMapper);
        this.universityService = universityService;
    }

    @Operation(
            summary = "Get all universities",
            description = "Get all universities."
    )
    @GetMapping("/universities")
    public Collection<UniversityResponseDto> getAll() {
        return convertManyToDTO(universityService.getAll());
    }

    @Operation(
            summary = "Create university",
            description = "Create university"
    )
    @PostMapping("/universities")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or hasRole('ROLE_REGISTRAR')")
    public ResponseEntity<UniversityResponseDto> create(@Validated @RequestBody UniversityCreateDto universityCreateDto) {

        University newUniversity = this.universityService.create(convertToEntity(universityCreateDto));

        return new ResponseEntity<>(convertToDto(newUniversity), HttpStatus.CREATED);
    }

    @Override
    protected Class<University> getEntityClass() {
        return University.class;
    }

    @Override
    protected Class<UniversityResponseDto> getDtoClass() {
        return UniversityResponseDto.class;
    }
}
