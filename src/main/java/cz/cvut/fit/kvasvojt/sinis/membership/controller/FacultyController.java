package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.FacultyService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.UniversityService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.CountryDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.FacultyGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.FacultyPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Faculty;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.University;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

@RestController
public class FacultyController extends AbstractController<Faculty, FacultyGetDto, FacultyPostDto> {

    private final FacultyService facultyService;
    private final UniversityService universityService;

    FacultyController(FacultyService facultyService, UniversityService universityService, ModelMapper modelMapper) {
        super(modelMapper);
        this.facultyService = facultyService;
        this.universityService = universityService;
    }


    @GetMapping("/faculties")
    List<FacultyGetDto> getAll() {
        return convertManyToDTO(facultyService.getAll());
    }

    @PostMapping("/universities/{universityId}/faculties")
    public ResponseEntity<?> create(@Validated @RequestBody FacultyPostDto newFaculty, @PathVariable Long universityId) {

        Optional<University> universityOptional = this.universityService.getById(universityId);

        if (universityOptional.isEmpty()) {
            return new ResponseEntity<>("University not found with ID: " + universityId, HttpStatus.NOT_FOUND);
        }
        Faculty newEntityFaculty;
        try {
            newEntityFaculty = this.facultyService.create(convertToEntity(newFaculty, universityOptional.get()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Faculty already exists.");
        }

        return new ResponseEntity<>(convertToDto(newEntityFaculty), HttpStatus.CREATED);
    }

    private Faculty convertToEntity(FacultyPostDto facultyPostDto, University university) {
        Faculty faculty = modelMapper.map(facultyPostDto, Faculty.class);
        faculty.setUniversity(university);
        return faculty;
    }

    /*
        private FacultyGetDto convertToDto(Faculty faculty) {
            return modelMapper.map(faculty, FacultyGetDto.class);
        }

        private List<FacultyGetDto> convertManyToDTO(Iterable<Faculty> faculties) {
            return StreamSupport.stream(faculties.spliterator(), false).toList()
                    .stream()
                    .map(this::convertToDto)
                    .collect(toList());
        }
    */
    @Override
    protected Class<Faculty> getEntityClass() {
        return Faculty.class;
    }

    @Override
    protected Class<FacultyGetDto> getDtoClass() {
        return FacultyGetDto.class;
    }

    @Override
    protected AbstractService<Faculty> getService() {
        return facultyService;
    }
}
