package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.SemesterService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.SemesterGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.SemesterPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.MyModelMapper;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
public class SemesterController extends MyModelMapper<Semester, SemesterGetDto, SemesterPostDto> {


    private final SemesterService semesterService;

    SemesterController(ModelMapper modelMapper, SemesterService semesterService) {
        super(modelMapper);
        this.semesterService = semesterService;
    }


    @GetMapping("/semesters")
    List<SemesterGetDto> getAll() {
        System.out.println(semesterService.getAll());
        return convertManyToDTO(semesterService.getAll());
    }


    @PostMapping("/semesters")
    public ResponseEntity<?> create(@Validated @RequestBody SemesterPostDto semesterPostDto, @AuthenticationPrincipal Member loginMember) {

        Semester newSemester = convertToEntity(semesterPostDto, loginMember);

        try {
            newSemester = this.semesterService.create(newSemester);
        } catch (TimeConflictException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
        }

        return new ResponseEntity<>(convertToDto(newSemester), HttpStatus.CREATED);
    }


    @PutMapping("/semesters/{semestersId}")

    public ResponseEntity<?> create(@Validated @RequestBody SemesterPostDto semesterPostDto, @PathVariable Long semestersId, @AuthenticationPrincipal Member loginMember) {

        Optional<Semester> semesterOptional = this.semesterService.getById(semestersId);

        if (semesterOptional.isEmpty()) {
            return new ResponseEntity<>("Semester not found with ID: " + semestersId, HttpStatus.NOT_FOUND);
        }

        Semester existingSemester = semesterOptional.get();
        existingSemester = updateEntity(semesterPostDto, existingSemester, loginMember);


        try {
            existingSemester = semesterService.update(existingSemester);
        } catch (TimeConflictException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
        }


        return new ResponseEntity<>(convertToDto(existingSemester), HttpStatus.OK);
    }


    private Semester updateEntity(SemesterPostDto semesterPostDto, Semester semester, Member updatedBy) {
        modelMapper.map(semesterPostDto, semester);

        semester.setUpdatedAt(new Date());
        semester.setUpdatedBy(updatedBy);
        return semester;
    }


    /* */


    protected Semester convertToEntity(SemesterPostDto semesterPostDto, Member updatedBy) {
        Semester newSemester = convertToEntity(semesterPostDto);
        newSemester.setUpdatedBy(updatedBy);
        return newSemester;
    }

    @Override
    protected Class<Semester> getEntityClass() {
        return Semester.class;
    }

    @Override
    protected Class<SemesterGetDto> getDtoClass() {
        return SemesterGetDto.class;
    }
}
