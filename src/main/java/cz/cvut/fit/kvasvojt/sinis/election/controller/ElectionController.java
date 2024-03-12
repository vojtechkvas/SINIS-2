package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionTypeService;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.ElectionGetDto;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.ElectionPostDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.domain.ElectionType;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeletedService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ElectionController extends AbstractDeleteController<Election, ElectionGetDto, ElectionPostDto> {

    private final ElectionService electionService;
    private final ElectionTypeService electionTypeService;

    ElectionController(ElectionService electionService, ModelMapper modelMapper, ElectionTypeService electionTypeService) {
        super(modelMapper);
        this.electionService = electionService;
        this.electionTypeService = electionTypeService;
    }


    @GetMapping("/elections")
        //  @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    List<ElectionGetDto> getValid(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return convertManyToDTO(electionService.getDeleted(isNotDeleted));
    }

    @GetMapping("/elections/{electionsId}")
        // @PreAuthorize("hasRole('ROLE_GOD_ADMIN') or (hasRole('ROLE_MEMBER') and #memberId == authentication.principal.getIdMember())")
    ElectionGetDto getValid(@PathVariable Long electionsId) {
        return convertToDto(electionService.getEntityById(electionsId));
    }


    @PostMapping("/elections")
    public ResponseEntity<?> create(@RequestBody @Validated ElectionPostDto electionPostDto, @AuthenticationPrincipal Member loginMember) {

        Election newElection = this.convertToEntity(electionPostDto, loginMember);

        newElection = this.electionService.create(newElection);

        return new ResponseEntity<>(convertToDto(newElection), HttpStatus.CREATED);

    }


    @Override
    @PatchMapping("/elections/{electionsId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long electionsId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, electionsId, loginMember);
    }


    protected Election convertToEntity(ElectionPostDto electionPostDto, Member member) {

        ElectionType electionType = electionTypeService.getByType(electionPostDto.getValidVoters());

        Election entity = super.convertToEntity(electionPostDto, member);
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
    protected Class<ElectionGetDto> getDtoClass() {
        return ElectionGetDto.class;
    }
}
