package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.AssociateFacultyService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.FacultyService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.AssociateFacultyGetDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.AssociateFaculty;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Faculty;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

@RestController
public class AssociateFacultyController {

    private final AssociateFacultyService associateFacultyService;

    private final FacultyService facultyService;

    private final ModelMapper modelMapper;
    private final MemberService memberService;

    AssociateFacultyController(AssociateFacultyService associateFacultyService, FacultyService facultyService, MemberService memberService, ModelMapper modelMapper) {
        this.associateFacultyService = associateFacultyService;
        this.facultyService = facultyService;
        this.memberService = memberService;
        this.modelMapper = modelMapper;
    }


    @GetMapping("/members/{memberId}/associate-faculty")
    List<AssociateFacultyGetDto> getAllMemberId(@PathVariable Long memberId) {
        return convertManyToDTO(associateFacultyService.readByMemberId(memberId));
    }

    @PostMapping("/members/{memberId}/faculties/{facultyId}/associate-faculty")
    public ResponseEntity<?> create(@Validated @RequestBody CreatedPostDto createdPostDto, @PathVariable Long memberId, @PathVariable Long facultyId, @AuthenticationPrincipal Member loginMember) {
        System.out.println("/members/{memberId}/faculties/{facultyId}/associate-faculty");
        Optional<Member> memberOptional = this.memberService.getById(memberId);

        if (memberOptional.isEmpty()) {
            return new ResponseEntity<>("Member not found with ID: " + memberId, HttpStatus.NOT_FOUND);
        }

        Optional<Faculty> facultyOptional = this.facultyService.getById(facultyId);

        if (facultyOptional.isEmpty()) {
            return new ResponseEntity<>("Faculty not found with ID: " + facultyId, HttpStatus.NOT_FOUND);
        }

        AssociateFaculty newAssociateFaculty = this.associateFacultyService.create(memberOptional.get(), facultyOptional.get(), loginMember, createdPostDto.getCreatedComment());

        return new ResponseEntity<>(convertToDto(newAssociateFaculty), HttpStatus.CREATED);
    }


    private AssociateFacultyGetDto convertToDto(AssociateFaculty associateFaculty) {
        return modelMapper.map(associateFaculty, AssociateFacultyGetDto.class);
    }

    private List<AssociateFacultyGetDto> convertManyToDTO(Iterable<AssociateFaculty> associateFaculties) {
        return StreamSupport.stream(associateFaculties.spliterator(), false).toList()
                .stream()
                .map(this::convertToDto)
                .collect(toList());
    }
}
