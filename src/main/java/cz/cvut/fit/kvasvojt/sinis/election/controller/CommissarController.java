package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractMemberController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.business.CommissarService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Commissar;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.dto.CommisarCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.dto.CommissarResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class CommissarController extends AbstractMemberController<Commissar, CommissarResponseDto, CommisarCreateDto> {


    private final CommissarService commissarService;
    private final ElectionService electionService;

    CommissarController(CommissarService commissarService, ModelMapper modelMapper, MemberService memberService, ElectionService electionService) {
        super(modelMapper, memberService);
        this.commissarService = commissarService;
        this.electionService = electionService;
    }

    @GetMapping("/elections/{idElection}/commissars")
    @PreAuthorize("@electionAuthorization.isCommissarOrChairMan(authentication, @electionService.getNotDeletedEntityById(#idElection))")
    Iterable<CommissarResponseDto> getAllByElectionsId(@PathVariable Long idElection, @RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(commissarService.getByElectionsId(idElection, isNotDeleted));
    }


    @PostMapping("/commissars")
    @PreAuthorize("@electionAuthorization.isCommissarOrChairMan(authentication, @electionService.getNotDeletedEntityById(#commisarCreateDto.getIdElection()))")
    public ResponseEntity<CommissarResponseDto> create(@Validated @RequestBody CommisarCreateDto commisarCreateDto, @AuthenticationPrincipal Member loginMember) {

        Commissar newCommissar = convertToEntity(commisarCreateDto, loginMember);
        newCommissar = this.commissarService.create(newCommissar);

        return new ResponseEntity<>(convertToDto(newCommissar), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/commissars/{idCommissar}")
    @PreAuthorize("@electionAuthorization.isCommissarOrChairMan(authentication, @commissarService.getNotDeletedEntityById(#idCommissar).getElection())")
    public ResponseEntity<CommissarResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long idCommissar, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idCommissar, loginMember);
    }

    @Override
    protected AbstractMemberService<Commissar> getService() {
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
