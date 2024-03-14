package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.CommissarService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.CommissarResponseDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Commissar;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class CommissarController extends AbstractDeleteAndMemberController<Commissar, CommissarResponseDto, CreatedCreateDto> {


    private final CommissarService commissarService;
    private final MemberService memberService;
    private final ElectionService electionService;

    CommissarController(CommissarService commissarService, ModelMapper modelMapper, MemberService memberService, ElectionService electionService) {
        super(modelMapper);
        this.commissarService = commissarService;
        this.memberService = memberService;
        this.electionService = electionService;
    }

    @GetMapping("/elections/{electionsId}/commissars")
    Iterable<CommissarResponseDto> getAllByElectionsId (@PathVariable Long electionsId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(commissarService.getByElectionsId(electionsId, isNotDeleted));
    }


    @PostMapping("/elections/{electionId}/member/{memberId}/commissars")
    public ResponseEntity<?> create(@Validated @RequestBody CreatedCreateDto createdCreateDto, @PathVariable Long electionId, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {

        Commissar newCommissar = convertToEntity(createdCreateDto, loginMember, electionId, memberId);
        newCommissar = this.commissarService.create(newCommissar);

        return new ResponseEntity<>(convertToDto(newCommissar), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/commissars/{commissarId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long commissarId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, commissarId, loginMember);
    }

    @Override
    protected AbstractDeletedAndMemberService<Commissar> getService() {
        return commissarService;
    }

    protected Commissar convertToEntity(CreatedCreateDto createdCreateDto, Member loginMember, Long electionId, Long memberId) {
        Election election = this.electionService.getNotDeletedEntityById(electionId);
        Member member = this.memberService.getValidEntityById(memberId);

        Commissar newCommissar = convertToEntity(createdCreateDto, loginMember);
        newCommissar.setElection(election);
        newCommissar.setMember(member);
        newCommissar.setCreatedBy(loginMember);

        return newCommissar;
    }

    @Override
    protected Class<Commissar> getEntityClass() {
        return Commissar.class;
    }

    @Override
    protected Class<CommissarResponseDto> getDtoClass() {
        return CommissarResponseDto.class;
    }
}
