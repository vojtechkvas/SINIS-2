package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionTypeService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.ElectionResponseDto;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.ElectionCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.domain.ElectionType;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedCreateDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
public class ElectionController extends AbstractDeleteController<Election, ElectionResponseDto, ElectionCreateDto> {

    private final ElectionService electionService;
    private final ElectionTypeService electionTypeService;

    ElectionController(ElectionService electionService, ModelMapper modelMapper, ElectionTypeService electionTypeService) {
        super(modelMapper);
        this.electionService = electionService;
        this.electionTypeService = electionTypeService;
    }


    @Override
    @GetMapping("/elections")
    //  @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    public Iterable<ElectionResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @GetMapping("/elections/{electionsId}")
        // @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    ElectionResponseDto getValid(@PathVariable Long electionsId) {
        return convertToDto(electionService.getEntityById(electionsId));
    }


    @PostMapping("/elections")
    public ResponseEntity<?> create(@RequestBody @Validated ElectionCreateDto electionCreateDto, @AuthenticationPrincipal Member loginMember) {

        Election newElection = this.convertToEntity(electionCreateDto, loginMember);

        newElection = this.electionService.create(newElection);

        return new ResponseEntity<>(convertToDto(newElection), HttpStatus.CREATED);

    }


    @Override
    @PatchMapping("/elections/{electionsId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedCreateDto deletedCreateDto, @PathVariable Long electionsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedCreateDto, electionsId, loginMember);
    }


    protected Election convertToEntity(ElectionCreateDto electionCreateDto, Member member) {

        ElectionType electionType = electionTypeService.getByType(electionCreateDto.getValidVoters());

        Election entity = super.convertToEntity(electionCreateDto, member);
        entity.setElectionType(electionType);

        return entity;
    }


    @Override
    protected AbstractDeletedService<Election> getService() {
        return electionService;
    }

    @Override
    protected Class<Election> getEntityClass() {
        return Election.class;
    }

    @Override
    protected Class<ElectionResponseDto> getDtoClass() {
        return ElectionResponseDto.class;
    }
}
