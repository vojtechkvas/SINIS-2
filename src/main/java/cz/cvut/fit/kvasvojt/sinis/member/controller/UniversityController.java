package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.member.business.UniversityService;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.UniversityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.UniversityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.University;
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

@RestController
public class UniversityController extends MyModelMapper<University, UniversityResponseDto, UniversityCreateDto> {

    private final UniversityService universityService;

    UniversityController(UniversityService universityService, ModelMapper modelMapper) {
        super(modelMapper);
        this.universityService = universityService;
    }


    @GetMapping("/universities")
    Iterable<UniversityResponseDto> getAll() {
        return convertManyToDTO(universityService.getAll());
    }

    @PostMapping("/universities")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or hasRole('ROLE_REGISTRAR')")
    public ResponseEntity<?> create(@Validated @RequestBody UniversityCreateDto universityCreateDto) {

        University newUniversity = this.universityService.create(convertToEntity(universityCreateDto));

        return new ResponseEntity<>(convertToDto(newUniversity), HttpStatus.CREATED);
    }

    /*
        private University convertToEntity(UniversityCreateDto universityCreateDto) {
            return modelMapper.map(universityCreateDto, University.class);
        }


        private UniversityCreateDto convertToDto(University university) {
            return modelMapper.map(university, UniversityCreateDto.class);
        }

        private Iterable<UniversityCreateDto> convertManyToDTO(Iterable<University> universities) {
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
    protected Class<UniversityResponseDto> getDtoClass() {
        return UniversityResponseDto.class;
    }
}
