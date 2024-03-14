package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.FacultyService;
import cz.cvut.fit.kvasvojt.sinis.member.business.UniversityService;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.FacultyResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.FacultyCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Faculty;
import cz.cvut.fit.kvasvojt.sinis.member.domain.University;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class FacultyController extends MyModelMapper<Faculty, FacultyResponseDto, FacultyCreateDto> {

    private final FacultyService facultyService;
    private final UniversityService universityService;

    FacultyController(FacultyService facultyService, UniversityService universityService, ModelMapper modelMapper) {
        super(modelMapper);
        this.facultyService = facultyService;
        this.universityService = universityService;
    }


    @GetMapping("/faculties")
    Iterable<FacultyResponseDto> getAll() {
        return convertManyToDTO(facultyService.getAll());
    }

    @PostMapping("/universities/{universityId}/faculties")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or hasRole('ROLE_REGISTRAR')")
    public ResponseEntity<?> create(@Validated @RequestBody FacultyCreateDto newFaculty, @PathVariable Long universityId) {

        University university = this.universityService.getEntityById(universityId);

        Faculty newEntityFaculty = this.facultyService.create(convertToEntity(newFaculty, university));

        return new ResponseEntity<>(convertToDto(newEntityFaculty), HttpStatus.CREATED);
    }

    private Faculty convertToEntity(FacultyCreateDto facultyCreateDto, University university) {
        Faculty faculty = modelMapper.map(facultyCreateDto, Faculty.class);
        faculty.setUniversity(university);
        return faculty;
    }

    /*
        private FacultyResponseDto convertToDto(Faculty faculty) {
            return modelMapper.map(faculty, FacultyResponseDto.class);
        }

        private Iterable<FacultyResponseDto> convertManyToDTO(Iterable<Faculty> faculties) {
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
    protected Class<FacultyResponseDto> getDtoClass() {
        return FacultyResponseDto.class;
    }
}
