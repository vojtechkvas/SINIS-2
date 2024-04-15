package cz.cvut.fit.kvasvojt.sinis.member.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.AttributeOfEntityTakenException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.CountryService;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.dto.*;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@Validated
public class MemberController extends AbstractModelMapperController<Member, MemberResponseDto, MemberCreateDto> {

    private final MemberService memberService;
    private final PasswordEncoder passwordEncoder;
    private final CountryService countryService;

    MemberController(MemberService memberService, ModelMapper modelMapper, PasswordEncoder passwordEncoder, CountryService countryService) {
        super(modelMapper);
        this.memberService = memberService;
        this.passwordEncoder = passwordEncoder;
        this.countryService = countryService;
    }

    @GetMapping("/members")
    @PreAuthorize("@memberAuthorization.canSeeAllMembersAndTheirMemberships(authentication)")
    Iterable<MemberResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isIdentityCheck,
                                       @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested
    ) {
        return convertManyToDTO(memberService.getAllMembersIdentityCheckAndDeletionCheck(isIdentityCheck, isDeletionRequested));
    }

    @GetMapping("/members/{idMember}")
    @PreAuthorize("@memberAuthorization.isRegistrarOrOwner(authentication, #idMember)")
    ResponseEntity<MemberAllResponseDto> getById(@PathVariable Long idMember) {
        Member member = this.memberService.getEntityById(idMember);

        return new ResponseEntity<>(convertToAllDto(member), HttpStatus.OK);
    }

    @PostMapping("/members")
    @PreAuthorize("@memberAuthorization.createMember(authentication, #newMemberDto)")
    public ResponseEntity<MemberAllResponseDto> create(@Validated @RequestBody MemberCreateDto newMemberDto, @AuthenticationPrincipal Member loginMember) {

        Member newMember = convertToEntity(newMemberDto, loginMember);
        newMember = this.memberService.create(newMember);

        return new ResponseEntity<>(convertToAllDto(newMember), HttpStatus.CREATED);
    }

    @PatchMapping("/members/{idMember}")
    @PreAuthorize("@memberAuthorization.isRegistrarAndNotOwner(authentication, #idMember)")
    public ResponseEntity<MemberAllResponseDto> deletionRequest(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long idMember, @AuthenticationPrincipal Member loginMember) {

        Member deleteMember = this.memberService.getEntityById(idMember);
        deleteMember = this.memberService.deleteRequest(loginMember, recordableDeleteEntityCreateDto.getDeletedComment(), deleteMember);

        return new ResponseEntity<>(convertToAllDto(deleteMember), HttpStatus.OK);
    }

    @PatchMapping("/members/{idMember}/passwords")
    @PreAuthorize("@memberAuthorization.changePassword(authentication, #changePasswordPatchDto, #idMember)")
    public ResponseEntity<MemberResponseDto> changePassword(@Validated @RequestBody ChangePasswordPatchDto changePasswordPatchDto, @PathVariable Long idMember, @AuthenticationPrincipal Member loginMember) {

        Member updateMember = this.memberService.getEntityById(idMember);

        updateMember = this.memberService.changePassword(changePasswordPatchDto.getOldPassword(), changePasswordPatchDto.getNewPassword(), updateMember);

        return new ResponseEntity<>(convertToDto(updateMember), HttpStatus.OK);
    }

    @Transactional
    @PutMapping("/members/{idMember}")
    @PreAuthorize("@memberAuthorization.updateMember(authentication, #updateMemberDto, @memberService.getEntityById(#idMember))")
    public ResponseEntity<MemberAllResponseDto> update(@Validated @RequestBody MemberPutDto updateMemberDto, @PathVariable Long idMember, @AuthenticationPrincipal Member loginMember) {


        Member member = this.memberService.getEntityById(idMember);

        if (memberService.existsByActiveEmail(updateMemberDto.getActiveEmail()) && !member.getActiveEmail().equals(updateMemberDto.getActiveEmail())) {
            throw new AttributeOfEntityTakenException("Email is already taken!");
        }


        Member newMember = convertToEntityUpdate(member, updateMemberDto, loginMember);


        newMember = this.memberService.update(newMember);

        return new ResponseEntity<>(convertToAllDto(newMember), HttpStatus.OK);
    }


    private Member convertToEntity(MemberCreateDto memberCreateDto, Member identityCheckBy) {

        Member member = convertToEntity(memberCreateDto);

        if (memberCreateDto.getIdentityCheck()) {
            member.setIdentityCheckBy(identityCheckBy);
            member.setIdentityCheck(true);
            member.setIdentityCheckAt(LocalDateTime.now());
        } else {
            member.setIdentityCheck(false);
        }

        return member;
    }

    @Override
    public Member convertToEntity(MemberCreateDto memberCreateDto) {
        Country country = this.countryService.getByCountryShort(memberCreateDto.getCountryShort());

        Member member = modelMapper.map(memberCreateDto, Member.class);
        member.setPassword(passwordEncoder.encode(memberCreateDto.getPassword()));
        member.setCountry(country);
        return member;
    }

    protected MemberAllResponseDto convertToAllDto(Member entity) {
        return modelMapper.map(entity, MemberAllResponseDto.class);
    }


    private Member convertToEntityUpdate(Member member, MemberPutDto memberPutDto, Member identityCheckBy) {
        Member newMember = convertToEntityUpdate(member, memberPutDto);

        if (memberPutDto.getIdentityCheck()) {
            newMember.setIdentityCheckBy(identityCheckBy);
            newMember.setIdentityCheck(true);
            newMember.setIdentityCheckAt(LocalDateTime.now());
        } else {
            newMember.setIdentityCheck(false);
        }

        return newMember;
    }

    private Member convertToEntityUpdate(Member member, MemberPutDto memberPutDto) {
        Country country = this.countryService.getByCountryShort(memberPutDto.getCountryShort());

        String passwordOld = member.getPassword();

        modelMapper.map(memberPutDto, member);

        if (memberPutDto.getPassword() == null || memberPutDto.getPassword().isBlank()) {
            member.setPassword(passwordOld);
        } else {
            member.setPassword(passwordEncoder.encode(memberPutDto.getPassword()));
        }

        member.setCountry(country);
        return member;
    }


    @Override
    protected Class<Member> getEntityClass() {
        return Member.class;
    }

    @Override
    protected Class<MemberResponseDto> getDtoClass() {
        return MemberResponseDto.class;
    }
}
