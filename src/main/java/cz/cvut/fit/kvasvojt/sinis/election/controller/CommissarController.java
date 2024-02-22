package cz.cvut.fit.kvasvojt.sinis.election.controller;

import cz.cvut.fit.kvasvojt.sinis.election.business.*;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.CommissarGetDto;
import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.CommissarPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.DeletedPostDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.*;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.AbstractDeleteController;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CommissarController extends AbstractDeleteController<Commissar, CommissarGetDto, CommissarPostDto> {


    private final CommissarService commissarService;
    private final MemberService memberService;
    private final CountryService countryService;

    CommissarController(CommissarService commissarService, ModelMapper modelMapper, MemberService memberService, CountryService countryService) {
        super(modelMapper);
        this.commissarService = commissarService;
        this.memberService = memberService;
        this.countryService = countryService;
    }


    @GetMapping("/members/{memberId}/commissares")
    List<CommissarGetDto> getAllByMemberId(@PathVariable Long memberId, @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(commissarService.readByMemberId(memberId, isDeletionRequested));
    }


    @PostMapping("/members/{memberId}/commissars")
    public ResponseEntity<?> create(@Validated @RequestBody CommissarPostDto commissarPostDto, @PathVariable Long memberId, @AuthenticationPrincipal Member loginMember) {
        Member member = this.memberService.getEntityById(memberId);

      //  Country country = this.countryService.getByCountryShort(commissarPostDto.getCountryShort());

        Commissar newCommissar = new Commissar() ;//= convertToEntity(commissarPostDto, loginMember, country, member);

        newCommissar = this.commissarService.create(newCommissar);

        return new ResponseEntity<>(convertToDto(newCommissar), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/commissares/{commissarId}")
    public ResponseEntity<?> deletion(@Validated @RequestBody DeletedPostDto deletedPostDto, @PathVariable Long commissarId, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(deletedPostDto, commissarId, loginMember);
    }

    @Override
    protected AbstractDeleteService<Commissar> getService() {
        return commissarService;
    }

    protected Commissar convertToEntity(CommissarPostDto commissarPostDto, Member createdBy, Country country, Member member) {
        Commissar newCommissar = convertToEntity(commissarPostDto);
        newCommissar.setCreatedBy(createdBy);
     //   newCommissar.setCountry(country);
        newCommissar.setMember(member);

        return newCommissar;
    }

    @Override
    protected Class<Commissar> getEntityClass() {
        return Commissar.class;
    }

    @Override
    protected Class<CommissarGetDto> getDtoClass() {
        return CommissarGetDto.class;
    }
}
