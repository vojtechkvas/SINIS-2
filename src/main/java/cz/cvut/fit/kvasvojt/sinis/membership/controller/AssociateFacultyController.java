package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.AssociateFacultyService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.FacultyService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.AssociateFacultyGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.AssociateFaculty;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Faculty;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AssociateFacultyController extends AbstractDeleteController<AssociateFaculty, AssociateFacultyGetDto, CreatedPostDto> {

    private final AssociateFacultyService associateFacultyService;

    private final FacultyService facultyService;


    private final MemberService memberService;

    public AssociateFacultyController(AssociateFacultyService associateFacultyService, FacultyService facultyService, MemberService memberService, ModelMapper modelMapper) {
        super(modelMapper);

        this.associateFacultyService = associateFacultyService;
        this.facultyService = facultyService;
        this.memberService = memberService;
    }


    @GetMapping("/members/{memberId}/associate-faculties")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    List<AssociateFacultyGetDto> getAllMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(associateFacultyService.getByMemberId(memberId, isNotDeleted));
    }

    @PostMapping("/members/{memberId}/faculties/{facultyId}/associate-faculties")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public ResponseEntity<?> create(@Validated @RequestBody CreatedPostDto createdPostDto, @PathVariable Long memberId, @PathVariable Long facultyId, @AuthenticationPrincipal Member loginMember) {
System.out.println(    "create create"      );
        AssociateFaculty newAssociateFaculty = convertToEntity(createdPostDto, loginMember, memberId, facultyId);
        newAssociateFaculty = this.associateFacultyService.create(newAssociateFaculty);

        return new ResponseEntity<>(convertToDto(newAssociateFaculty), HttpStatus.CREATED);
    }

    @Override
    @PatchMapping("/associate-faculties/{associateFacultyId}")
    @PreAuthorize("hasRole('ROLE_NET_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long addressId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, addressId, loginMember);
    }


    protected AssociateFaculty convertToEntity(CreatedPostDto createdPostDto, Member loginMember, Long memberId, Long facultyId) {

        Member member = this.memberService.getEntityById(memberId);
        Faculty faculty = this.facultyService.getEntityById(facultyId);

        AssociateFaculty newAssociateFaculty = convertToEntity(createdPostDto);
        newAssociateFaculty.setCreatedBy(loginMember);
        newAssociateFaculty.setFaculty(faculty);
        newAssociateFaculty.setMember(member);

        return newAssociateFaculty;
    }

    @Override
    protected Class<AssociateFaculty> getEntityClass() {
        return AssociateFaculty.class;
    }

    @Override
    protected Class<AssociateFacultyGetDto> getDtoClass() {
        return AssociateFacultyGetDto.class;
    }

    @Override
    protected AbstractDeleteService<AssociateFaculty> getService() {
        return associateFacultyService;
    }
}
