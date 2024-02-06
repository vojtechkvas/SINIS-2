package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.UniversityService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.UniversityDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.University;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

@RestController
public class UniversityController {

    private final UniversityService universityService;
    private final ModelMapper modelMapper;

    UniversityController(UniversityService universityService, ModelMapper modelMapper) {
        this.universityService = universityService;
        this.modelMapper = modelMapper;
    }


    @GetMapping("/universities")
        // @PreAuthorize("hasRole('ROLE_NET_ADMIN') or hasRole('ROLE_REGISTRAR') or hasRole('ROLE_GOD_ADMIN')")
    List<UniversityDto> getAll() {
        return convertManyToDTO(universityService.getAll());
    }

    @PostMapping("/universities")
    public ResponseEntity<?> create(@Validated @RequestBody UniversityDto newUniversity) {

        System.out.println(newUniversity);
        System.out.println(newUniversity);
        System.out.println(newUniversity);

        try {
            this.universityService.create(convertToEntity(newUniversity));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("University already exists.");
        }

        return new ResponseEntity<>(newUniversity, HttpStatus.CREATED);
    }

    private University convertToEntity(UniversityDto universityDto) {
        return modelMapper.map(universityDto, University.class);
    }


    private UniversityDto convertToDto(University university) {
        return modelMapper.map(university, UniversityDto.class);
    }

    private List<UniversityDto> convertManyToDTO(Iterable<University> universities) {
        return StreamSupport.stream(universities.spliterator(), false).toList()
                .stream()
                .map(this::convertToDto)
                .collect(toList());
    }
}
