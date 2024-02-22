package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.OfflineVotesService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.OfflineVotesGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.business.FacultyService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.OfflineVotes;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

@RestController
public class OfflineVotesController {

    private final OfflineVotesService offlineVotesService;

    private final FacultyService facultyService;

    private final ModelMapper modelMapper;
    private final MemberService memberService;

    OfflineVotesController(OfflineVotesService offlineVotesService, FacultyService facultyService, MemberService memberService, ModelMapper modelMapper) {
        this.offlineVotesService = offlineVotesService;
        this.facultyService = facultyService;
        this.memberService = memberService;
        this.modelMapper = modelMapper;
    }

/*
    @GetMapping("/members/{memberId}/associate-faculty")
    List<OfflineVotesGetDto> getAllMemberId(@PathVariable Long memberId) {
        return convertManyToDTO(offlineVotesService.readByMemberId(memberId));
    }
*/
    @PostMapping("/membcvers/{memberId}/faculties/{facultyId}/associate-faculty")
    public ResponseEntity<?> create(@Validated @RequestBody CreatedPostDto createdPostDto, @PathVariable Long memberId, @PathVariable Long facultyId, @AuthenticationPrincipal Member loginMember) {
        Member member = this.memberService.getEntityById(memberId);


        OfflineVotes newOfflineVotes = new OfflineVotes();

           //     this.offlineVotesService.create(member, faculty, loginMember, createdPostDto.getCreatedComment());

        return new ResponseEntity<>(convertToDto(newOfflineVotes), HttpStatus.CREATED);
    }


    private OfflineVotesGetDto convertToDto(OfflineVotes offlineVotes) {
        return modelMapper.map(offlineVotes, OfflineVotesGetDto.class);
    }

    private List<OfflineVotesGetDto> convertManyToDTO(Iterable<OfflineVotes> associateFaculties) {
        return StreamSupport.stream(associateFaculties.spliterator(), false).toList()
                .stream()
                .map(this::convertToDto)
                .collect(toList());
    }
}
