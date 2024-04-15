package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionService;
import cz.cvut.fit.kvasvojt.sinis.election.business.ElectionTypeService;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.domain.ElectionType;
import cz.cvut.fit.kvasvojt.sinis.election.dto.ElectionCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.dto.ElectionResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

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
    public Collection<ElectionResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @GetMapping("/elections/{electionsId}")
    public ElectionResponseDto getValid(@PathVariable Long electionsId) {
        return convertToDto(electionService.getEntityById(electionsId));
    }


    @PostMapping("/elections")
    @PreAuthorize("@electionAuthorization.isChairMan(authentication)")
    public ResponseEntity<ElectionResponseDto> create(@RequestBody @Validated ElectionCreateDto electionCreateDto, @AuthenticationPrincipal Member loginMember) {

        Election newElection = this.convertToEntity(electionCreateDto, loginMember);

        newElection = this.electionService.create(newElection);

        return new ResponseEntity<>(convertToDto(newElection), HttpStatus.CREATED);

    }


    @Override
    @PatchMapping("/elections/{idElection}")
    @PreAuthorize("@electionAuthorization.isChairMan(authentication)")
    public ResponseEntity<ElectionResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long idElection, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idElection, loginMember);
    }


    protected Election convertToEntity(ElectionCreateDto electionCreateDto, Member member) {

        ElectionType electionType = electionTypeService.getByType(electionCreateDto.getValidVoters());

        Election entity = super.convertToEntity(electionCreateDto, member);
        entity.setElectionType(electionType);

        return entity;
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
    protected Class<ElectionResponseDto> getDtoClass() {
        return ElectionResponseDto.class;
    }
}
