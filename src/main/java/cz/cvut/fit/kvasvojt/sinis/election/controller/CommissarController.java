package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.CommissarService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Commissar;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.dto.CommisarCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.dto.CommissarResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedAndMemberService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteAndMemberController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.DeletedCreateDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class CommissarController extends AbstractDeleteAndMemberController<Commissar, CommissarResponseDto, CommisarCreateDto> {


    private final CommissarService commissarService;
    private final ElectionService electionService;

    CommissarController(CommissarService commissarService, ModelMapper modelMapper, MemberService memberService, ElectionService electionService) {
        super(modelMapper, memberService);
        this.commissarService = commissarService;
        this.electionService = electionService;
    }

    @GetMapping("/elections/{electionsId}/commissars")
    Iterable<CommissarResponseDto> getAllByElectionsId(@PathVariable Long electionsId, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(commissarService.getByElectionsId(electionsId, isNotDeleted));
    }


    @PostMapping("/commissars")
    public ResponseEntity<?> create(@Validated @RequestBody CommisarCreateDto commisarCreateDto, @AuthenticationPrincipal Member loginMember) {

        Commissar newCommissar = convertToEntity(commisarCreateDto, loginMember);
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

    @Override
    protected Commissar convertToEntity(CommisarCreateDto commisarCreateDto, Member loginMember) {

        Election election = this.electionService.getNotDeletedEntityById(commisarCreateDto.getIdElection());

        Commissar newCommissar = super.convertToEntity(commisarCreateDto, loginMember);
        newCommissar.setElection(election);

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
