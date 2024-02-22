package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.*;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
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
public class ElectionController extends AbstractDeleteController<Election, ElectionGetDto, ElectionPostDto> {

    private final ElectionService electionService;
    private final MemberService memberService;

    ElectionController(ElectionService electionService, MemberService memberService, ModelMapper modelMapper) {
        super(modelMapper);
        this.electionService = electionService;
        this.memberService = memberService;
    }

/*
    @GetMapping("/members/{memberId}/role-assignments")
    @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    List<ElectionGetDto> getAll(@PathVariable Long memberId) {
        return convertManyToDTO(electionService.readByMemberId(memberId));
    }
*/

    @PostMapping("/memdfsdsbers/{memberId}/role-assignments")
    // @PreAuthorize("hasRole('ROLE_GOD_ADMIN')")

    public ResponseEntity<?> create(@RequestBody @Validated ElectionPostDto electionPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Member member = this.memberService.getEntityById(memberId);

        Election   newElection = this.electionService.create(loginMember, electionPostDto, member);

        return new ResponseEntity<>(convertToDto(newElection), HttpStatus.CREATED);

    }


    @Override
    @PatchMapping("/rosdfle-assignments/{electionsId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long electionsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, electionsId, loginMember);
    }

    @Override
    protected AbstractDeleteService<Election> getService() {
        return electionService;
    }

    @Override
    protected Class<Election> getEntityClass() {
        return Election.class;
    }

    @Override
    protected Class<ElectionGetDto> getDtoClass() {
        return ElectionGetDto.class;
    }
}
