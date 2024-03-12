package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.FacultyService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.UniversityService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.FacultyGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.FacultyPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Faculty;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.University;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FacultyController extends MyModelMapper<Faculty, FacultyGetDto, FacultyPostDto> {

    private final FacultyService facultyService;
    private final UniversityService universityService;

    FacultyController(FacultyService facultyService, UniversityService universityService, ModelMapper modelMapper) {
        super(modelMapper);
        this.facultyService = facultyService;
        this.universityService = universityService;
    }


    @GetMapping("/faculties")
    Iterable<FacultyGetDto> getAll() {
        return convertManyToDTO(facultyService.getAll());
    }

    @PostMapping("/universities/{universityId}/faculties")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or hasRole('ROLE_REGISTRAR')")
    public ResponseEntity<?> create(@Validated @RequestBody FacultyPostDto newFaculty, @PathVariable Long universityId) {

        University university = this.universityService.getEntityById(universityId);

        Faculty newEntityFaculty = this.facultyService.create(convertToEntity(newFaculty, university));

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

        private Iterable<FacultyGetDto> convertManyToDTO(Iterable<Faculty> faculties) {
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
}
