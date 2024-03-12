package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.UniversityService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.UniversityGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.UniversityPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.University;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UniversityController extends MyModelMapper<University, UniversityGetDto, UniversityPostDto> {

    private final UniversityService universityService;

    UniversityController(UniversityService universityService, ModelMapper modelMapper) {
        super(modelMapper);
        this.universityService = universityService;
    }


    @GetMapping("/universities")
    Iterable<UniversityGetDto> getAll() {
        return convertManyToDTO(universityService.getAll());
    }

    @PostMapping("/universities")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or hasRole('ROLE_REGISTRAR')")
    public ResponseEntity<?> create(@Validated @RequestBody UniversityPostDto universityPostDto) {

        University newUniversity = this.universityService.create(convertToEntity(universityPostDto));

        return new ResponseEntity<>(convertToDto(newUniversity), HttpStatus.CREATED);
    }

    /*
        private University convertToEntity(UniversityPostDto universityPostDto) {
            return modelMapper.map(universityPostDto, University.class);
        }


        private UniversityPostDto convertToDto(University university) {
            return modelMapper.map(university, UniversityPostDto.class);
        }

        private Iterable<UniversityPostDto> convertManyToDTO(Iterable<University> universities) {
            return StreamSupport.stream(universities.spliterator(), false).toList()
                    .stream()
                    .map(this::convertToDto)
                    .collect(toList());
        }
    */
    @Override
    protected Class<University> getEntityClass() {
        return University.class;
    }

    @Override
    protected Class<UniversityGetDto> getDtoClass() {
        return UniversityGetDto.class;
    }
}
